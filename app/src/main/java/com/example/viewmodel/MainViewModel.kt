package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.SchoolInfo
import com.example.data.Student
import com.example.data.TeacherData
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    private val _currentUser = MutableStateFlow<FirebaseUser?>(auth.currentUser)
    val currentUser = _currentUser.asStateFlow()

    private val _schoolInfo = MutableStateFlow(SchoolInfo())
    val schoolInfo = _schoolInfo.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _selectedClass = MutableStateFlow("All")
    val selectedClass = _selectedClass.asStateFlow()

    val filteredStudents: StateFlow<List<Student>> = combine(_schoolInfo, _searchQuery, _selectedClass) { info, query, selectedCls ->
        info.students
            .filter { student ->
                (selectedCls == "All" || student.newClass.contains(selectedCls, ignoreCase = true)) &&
                (query.isEmpty() || student.name.contains(query, ignoreCase = true) || student.id.contains(query) || student.cn.contains(query, ignoreCase = true))
            }
            .sortedBy { it.name }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    init {
        auth.addAuthStateListener { firebaseAuth ->
            _currentUser.value = firebaseAuth.currentUser
            if (firebaseAuth.currentUser != null) {
                fetchSchoolInfo()
            }
        }
    }

    fun signIn(email: String, pass: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        auth.signInWithEmailAndPassword(email, pass)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onError(it.message ?: "Authentication failed") }
    }

    fun signUp(email: String, pass: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        auth.createUserWithEmailAndPassword(email, pass)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onError(it.message ?: "Registration failed") }
    }

    private fun fetchSchoolInfo() {
        db.collection("appData").document("schoolInfo")
            .addSnapshotListener { snapshot, error ->
                if (error != null) return@addSnapshotListener
                if (snapshot != null && snapshot.exists()) {
                    val info = snapshot.toObject(SchoolInfo::class.java)
                    if (info != null) {
                        _schoolInfo.value = info
                    }
                }
            }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun updateSelectedClass(cls: String) {
        _selectedClass.value = cls
    }
}

