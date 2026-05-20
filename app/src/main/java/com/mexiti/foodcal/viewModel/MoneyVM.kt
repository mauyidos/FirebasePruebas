package com.mexiti.foodcal.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.mexiti.foodcal.model.MoneyModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class MoneyVM: ViewModel() {
    private val db = Firebase.firestore

    private val _dataMoney = MutableStateFlow<List<MoneyModel>>(emptyList())

    val dataMoney: StateFlow<List<MoneyModel>> = _dataMoney

    val state by mutableStateOf(MoneyModel())

    var total by mutableStateOf(0)
        private set

    fun fetchData() {
        db.collection("Money").orderBy("cantidad")
            .addSnapshotListener {
                    querySnapshot, error ->
                if (error != null) {
                    return@addSnapshotListener
                }
                val documents = mutableListOf<MoneyModel>()
                if(querySnapshot != null) {
                    for(document in querySnapshot) {
                        val myDocument = document.toObject(MoneyModel::class.java)
                            .copy(idDoc = document.id)
                        documents.add(myDocument)
                    }
                }
                _dataMoney.value = documents
            }
    }

    fun calcularTotal(cantidad: Int) {
        total += cantidad
    }
}