package com.example.quiizapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.quiizapp.databinding.ActivityMainBinding
import com.google.firebase.database.FirebaseDatabase
import android.view.View

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    lateinit var quizModelList: MutableList<QuizModel>
    lateinit var adapter: QuizListAdapter



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)


            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.progress_bar)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
            quizModelList = mutableListOf()
            getDataFromFirebase()


        }
         private fun setupRecyclerView() {
             binding.progressBar.visibility = View.GONE
            adapter = QuizListAdapter(quizModelList)
            binding.recyclerView.layoutManager = LinearLayoutManager(this)
            binding.recyclerView.adapter = adapter
        }

        private fun getDataFromFirebase() {
            //dummy data

            // val listQuestionModel = mutableListOf<QuestionModel>()
            //  listQuestionModel.add(QuestionModel("what is the solution to the equation 3x+7=16?", mutableListOf("1","3","4","5"),"3"))
            // listQuestionModel.add(QuestionModel("If a triangle has sides of length 3 cm,4 cm,5 cm,what kind of triangle is it", mutableListOf("Right-angled","Equilateral","Isosceles","Scalene"),"Right-angled"))
            //listQuestionModel.add(QuestionModel("What is value of sin(30)?", mutableListOf("1","0.5","0","0.707"),"0.5"))
            //listQuestionModel.add(QuestionModel("What is the value of sin(30°)?", mutableListOf("1","0.5","0","0.707"),"0.5"))
            //estionModel("If the diameter of a circle is 14 cm, what is the circumference (π = 3.14)?", mutableListOf("43.96 cm","44 cm","28 cm","22 cm"),"43.96 cm"))
            //s","50"))

            binding.progressBar.visibility = View.VISIBLE
            FirebaseDatabase.getInstance().reference
                .get()
                .addOnSuccessListener { dataSnapshot ->
                    if (dataSnapshot.exists()) {
                        for (snapshot in dataSnapshot.children) {
                            val quizModel = snapshot.getValue(QuizModel::class.java)
                            if (quizModel != null) {
                                quizModelList.add(quizModel)
                            }
                        }
                    }
                    setupRecyclerView()
                }


        }
    }


