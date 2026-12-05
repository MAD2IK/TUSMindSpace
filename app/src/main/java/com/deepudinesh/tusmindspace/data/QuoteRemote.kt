package com.deepudinesh.tusmindspace.data

import com.google.firebase.firestore.FirebaseFirestore

object QuoteRemote {
    private val db get() = FirebaseFirestore.getInstance()

    fun fetch(onResult: (List<Quote>) -> Unit) {
        db.collection("quotes").get()
            .addOnSuccessListener { snap ->
                onResult(snap.documents.mapNotNull { doc ->
                    val text = doc.getString("text") ?: return@mapNotNull null
                    Quote(
                        text = text,
                        author = doc.getString("author").orEmpty(),
                        mood = doc.getLong("mood")?.toInt() ?: 3
                    )
                })
            }
    }
}
