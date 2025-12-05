package com.example.zd2_1_potapov

import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EntriesActivity : AppCompatActivity() {
    private lateinit var binding: ActivityEntriesBinding
    private lateinit var adapter: EntriesAdapter
    private lateinit var db: StepDatabase
    private lateinit var repository: StepRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEntriesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        db = StepDatabase.getDatabase(this)
        repository = StepRepository(db.stepDao())

        loadEntries()

        binding.btnAdd.setOnClickListener {
            val stepsStr = binding.etSteps.text.toString().trim()
            if (stepsStr.isEmpty()) {
                Toast.makeText(this, "Введите количество шагов", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val steps = stepsStr.toInt()
            val date = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date())

            lifecycleScope.launch {
                repository.insert(StepEntry(date = date, steps = steps))
                loadEntries()
            }
        }
    }

    private fun setupRecyclerView() {
        adapter = EntriesAdapter { entry ->
            lifecycleScope.launch {
                repository.delete(entry)
                loadEntries()
            }
        }
        binding.rvEntries.adapter = adapter
        binding.rvEntries.layoutManager = LinearLayoutManager(this)
    }

    private fun loadEntries() {
        lifecycleScope.launch {
            val entries = repository.getAllEntries()
            adapter.submitList(entries)
        }
    }
}