package com.example.fragments

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FlowExampleViewModel : ViewModel() {

    // StateFlow Example - Represents a state that can be observed
    // StateFlow always maintains the latest value and requires an initial value
    private val _counter = MutableStateFlow(0)
    val counter = _counter.asStateFlow()

    // SharedFlow Example - Represents events/actions
    // SharedFlow doesn't require an initial value and can be configured with different replay behaviors
    private val _events = MutableSharedFlow<String>(replay = 0)
    val events = _events.asSharedFlow()

    // StateFlow with configuration example
    private val _temperature = MutableStateFlow(20.0)
    val temperature = _temperature.asStateFlow()

    // SharedFlow with configuration example
    private val _notifications = MutableSharedFlow<String>(
        replay = 3,        // Keep last 3 emissions
        extraBufferCapacity = 2   // Additional buffer capacity
    )
    val notifications = _notifications.asSharedFlow()

    // Example functions to demonstrate usage

    // StateFlow update example
    fun incrementCounter() {
        _counter.value += 1
    }

    // SharedFlow emit example
    fun sendEvent(message: String) {
        viewModelScope.launch {
            _events.emit(message)
        }
    }

    // Simulated temperature updates
    fun startTemperatureUpdates() {
        viewModelScope.launch {
            while (true) {
                delay(1000)
                val randomChange =
                    (-5..5).random() / 10.0  // Creates a random value between -0.5 and 0.5
                _temperature.value += randomChange
            }
        }
    }

    // Example of sending notifications
    fun sendNotification(message: String) {
        viewModelScope.launch {
            _notifications.emit(message)
        }
    }

    // Example of transforming StateFlow
    val formattedTemperature = temperature
        .map { "Current temperature: ${"%.1f".format(it)}°C" }
        .stateIn(
            viewModelScope,
            SharingStarted.Lazily,
            "No temperature reading"
        )
}

/*
Key Differences between StateFlow and SharedFlow:

1. Initial Value:
   - StateFlow requires an initial value
   - SharedFlow doesn't require an initial value

2. Value Caching:
   - StateFlow always holds the latest value
   - SharedFlow can be configured with different replay caches

3. Use Cases:
   - StateFlow: For representing state (UI state, user preferences, settings)
   - SharedFlow: For representing events (notifications, navigation events, one-time actions)

4. Configuration:
   - StateFlow: Simple, mainly for state representation
   - SharedFlow: Highly configurable with replay cache, buffer capacity, and emission behavior

Common Interview Questions:

Q1: When would you use StateFlow vs SharedFlow?
A: Use StateFlow when you need to represent a state that always has a value (like UI state),
   Use SharedFlow for events or actions that don't need a persistent value (like navigation events)

Q2: What is the difference between replay cache and buffer capacity in SharedFlow?
A: Replay cache stores past emissions for new collectors
   Buffer capacity is for handling slow collectors without suspending emitters

Q3: How does StateFlow handle multiple subscribers?
A: StateFlow automatically shares the latest value with all subscribers and ensures all subscribers
   get updates synchronously

Q4: What happens when a SharedFlow's buffer is full?
A: It depends on the configuration:
   - By default, it suspends the emitter
   - With onBufferOverflow policy, it can drop oldest/newest items

Q5: How can you convert a regular Flow to StateFlow or SharedFlow?
A: Use .stateIn() for StateFlow or .shareIn() for SharedFlow with appropriate scope and configuration

Best Practices:
1. Use StateFlow for UI state management
2. Use SharedFlow for events and one-time actions
3. Consider using buffer and replay settings based on your use case
4. Always handle flow collection in a coroutine scope
5. Use viewModelScope for ViewModels
*/
