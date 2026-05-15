package com.example.santepriceindex.data

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class PriceRepository {
    fun getCommodities(): LiveData<List<Commodity>> {
        val liveData = MutableLiveData<List<Commodity>>()
        
        // Provide mock data initially so the app works even without Firebase configured
        val mockData = listOf(
            Commodity("1", "Onion", 25.0, "UP"),
            Commodity("2", "Tomato", 40.0, "DOWN"),
            Commodity("3", "Potato", 20.0, "STABLE"),
            Commodity("4", "Carrot", 50.0, "UP"),
            Commodity("5", "Cabbage", 30.0, "DOWN")
        )
        liveData.value = mockData

        // Try to fetch from Firebase
        try {
            val database = FirebaseDatabase.getInstance()
            val commoditiesRef = database.getReference("commodities")
            
            commoditiesRef.addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    if (snapshot.exists()) {
                        val list = mutableListOf<Commodity>()
                        for (child in snapshot.children) {
                            val commodity = child.getValue(Commodity::class.java)
                            if (commodity != null) {
                                list.add(commodity)
                            }
                        }
                        if (list.isNotEmpty()) {
                            liveData.value = list
                        }
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    // Keep mock data if Firebase fails or is unconfigured
                }
            })
        } catch (e: Exception) {
            // Firebase not initialized properly (likely missing google-services.json)
            // It will continue to use the mock data seamlessly.
        }

        return liveData
    }
}
