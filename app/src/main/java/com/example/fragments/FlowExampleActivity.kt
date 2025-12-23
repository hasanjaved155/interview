package com.example.fragments

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.interview.R
import kotlinx.coroutines.launch

class FlowExampleActivity : ComponentActivity() {
    private val viewModel: FlowExampleViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_flow_example)

        setupObservers()
        setupClickListeners()

        // Start temperature updates simulation
        viewModel.startTemperatureUpdates()
    }

    private fun setupObservers() {
        // Example 1: E-commerce App - Shopping Cart Counter
        // StateFlow is perfect for this as it represents the current state of cart items
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.counter.collect { count ->
                    findViewById<TextView>(R.id.cartCounterText).text =
                        getString(R.string.cart_items_count, count)
                }
            }
        }

        // Example 2: Weather App - Real-time Temperature Updates
        // StateFlow for continuously updating temperature
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.formattedTemperature.collect { temp ->
                    findViewById<TextView>(R.id.temperatureText).text = temp
                }
            }
        }

        // Example 3: Social Media App - Real-time Notifications
        // SharedFlow for push notifications as they are events
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.notifications.collect { notification ->
                    showNotification(notification)
                }
            }
        }

        // Example 4: Chat App - Message Events
        // SharedFlow for chat messages as they are events
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.events.collect { message ->
                    showMessage(message)
                }
            }
        }
    }

    private fun setupClickListeners() {
        // Example 1: Adding item to cart
        findViewById<Button>(R.id.addToCartButton).setOnClickListener {
            viewModel.incrementCounter() // Updates cart counter StateFlow
        }

        // Example 3: Simulate receiving a notification
        findViewById<Button>(R.id.simulateNotificationButton).setOnClickListener {
            viewModel.sendNotification(getString(R.string.new_friend_request))
        }

        // Example 4: Simulate sending a chat message
        findViewById<Button>(R.id.sendMessageButton).setOnClickListener {
            viewModel.sendEvent(getString(R.string.test_chat_message))
        }
    }

    private fun showNotification(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    private fun showMessage(message: String) {
        findViewById<TextView>(R.id.chatMessagesText).append("\n$message")
    }
}

/*
Real-World Examples Explanation:

1. E-commerce App (StateFlow)
   - Use Case: Shopping Cart Counter
   - Why StateFlow?
     - Always needs an initial value (0 items)
     - Represents current state
     - All observers need the latest value
   - Example: Amazon's cart counter

2. Weather App (StateFlow)
   - Use Case: Temperature Updates
   - Why StateFlow?
     - Needs initial value (current temperature)
     - Represents current state
     - Latest value matters most
   - Example: Weather apps like AccuWeather

3. Social Media Notifications (SharedFlow)
   - Use Case: Push Notifications
   - Why SharedFlow?
     - No initial value needed
     - Events can be missed (when app is closed)
     - Configurable replay cache for recent notifications
   - Example: Facebook/Instagram notifications

4. Chat Application (SharedFlow)
   - Use Case: Message Events
   - Why SharedFlow?
     - Events are one-time occurrences
     - No need for initial value
     - Can configure buffer for offline messages
   - Example: WhatsApp/Telegram messages

Key Implementation Notes:
1. Using repeatOnLifecycle for lifecycle-aware collection
2. Proper coroutine scope management
3. UI updates in the main thread
4. Error handling (not shown but important in real apps)
*/
