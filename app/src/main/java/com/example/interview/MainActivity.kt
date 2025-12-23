package com.example.interview

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.fragments.FlowExampleActivity
import com.example.service.MyStartedService

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val startBtn: Button = findViewById(R.id.startServiceBtn)
        val stopBtn: Button = findViewById(R.id.stopServiceBtn)
        val flowExampleBtn: Button = findViewById(R.id.flowExampleBtn)

        // Start Service
        startBtn.setOnClickListener {
            val intent = Intent(this, MyStartedService::class.java)
            startService(intent)
        }

        // Stop Service
        stopBtn.setOnClickListener {
            val intent = Intent(this, MyStartedService::class.java)
            stopService(intent)
        }

        // Launch Flow Examples
        flowExampleBtn.setOnClickListener {
            val intent = Intent(this, FlowExampleActivity::class.java)
            startActivity(intent)
        }
//        val fragment = MyFragment()
//        supportFragmentManager.beginTransaction()
//            .add(R.id.fragmentContainer, fragment)
//            .commit()
//        val handler = Handler(Looper.getMainLooper())
//
//        Thread{
//            // background work
//            Thread.sleep(10000)
//            // send message to thread which has looper
//            handler.post {
//                // post back to main thread
//                Toast.makeText(this,"message from thread", Toast.LENGTH_SHORT).show()
//            }
//
//        }.start()

        //-------------handler+looper--------------//
//        Toast.makeText(this,"thread : ${Thread.currentThread().name}", Toast.LENGTH_SHORT).show()
//        val worker = WorkerThread()
//        worker.start()
//        Thread.sleep(5000)
//        worker.handler.post {
//            Toast.makeText(this,"worker thread : ${Thread.currentThread().name}", Toast.LENGTH_SHORT).show()
//        }

        //------------------handler thread----------------//

//        val handleThread = HandlerThread("MyHandlerThread")
//        handleThread.start()
//        Toast.makeText(this,"thread : ${Thread.currentThread().name}", Toast.LENGTH_SHORT).show()
//        Thread.sleep(10000)
//        val handler = Handler(handleThread.looper)
//        handler.post {
//            Toast.makeText(this,"handler thread : ${Thread.currentThread().name}", Toast.LENGTH_SHORT).show()
//        }

//        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
//        val data = listOf("apple","banana","orange","mango","pineapple","grapes")
//
//        recyclerView.layoutManager = LinearLayoutManager(this)
//
//        val adapter = MyAdapter(data)
//        recyclerView.adapter = adapter
    }
}
