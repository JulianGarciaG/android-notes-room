package com.example.notesapp.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.notesapp.data.Note
import com.example.notesapp.databinding.ActivityMainBinding
import com.example.notesapp.viewModel.NoteViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var noteViewModel: NoteViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Usar ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inicializar el Adapter
        val adapter = NoteAdapter { note ->
            noteViewModel.delete(note)
        }

        // Configurar RecyclerView
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        // Inicializar ViewModel
        noteViewModel = ViewModelProvider(this)[NoteViewModel::class.java]
        noteViewModel.allNotes.observe(this) { notes ->
            adapter.setData(notes)
        }

        // Evento para botón
        binding.btnAdd.setOnClickListener {
            val title = binding.etTitle.text.toString()
            val body = binding.etBody.text.toString()
            if (title.isNotEmpty() && body.isNotEmpty()) {
                val note = Note(title = title, body = body)
                noteViewModel.insert(note)
                binding.etTitle.text.clear()
                binding.etBody.text.clear()
            }
        }
    }
}
