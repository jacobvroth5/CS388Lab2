package com.example.cs388lab2

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    lateinit var emails: MutableList<Email>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val emailsRv = findViewById<RecyclerView>(R.id.emailsRv)
        val loadMoreBtn = findViewById<Button>(R.id.loadMoreBtn)

        emails = EmailFetcher.getEmails()

        val adapter = EmailAdapter(emails)

        emailsRv.adapter = adapter

        emailsRv.layoutManager = LinearLayoutManager(this)

        loadMoreBtn.setOnClickListener {
            val newEmails = EmailFetcher.getNext5Emails()
            emails.addAll(newEmails)
            adapter.notifyDataSetChanged()
        }
    }
}