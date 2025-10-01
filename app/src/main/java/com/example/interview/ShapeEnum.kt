package com.example.interview

enum class ShapeEnum(val sides: Int) {
    SQUARE(4),
    TRIANGLE(3),
    CIRCLE(0)
}

fun fetchShapeDetails(shape: Int): ShapeEnum {
    return when (shape) {
        4 -> {
            ShapeEnum.SQUARE
        }

        3 -> {
            ShapeEnum.TRIANGLE
        }

        else -> {
            ShapeEnum.CIRCLE
        }
    }
}

fun showShape(shape: ShapeEnum) {
    when (shape) {
        ShapeEnum.SQUARE -> println("Square has ${shape.sides} sides")
        ShapeEnum.TRIANGLE -> println("Triangle has ${shape.sides} sides")
        ShapeEnum.CIRCLE -> println("Circle has ${shape.sides} sides")
    }
}

fun main() {
    val shape1 = fetchShapeDetails(4)
    showShape(shape1)

    val shape2 = fetchShapeDetails(0)
    showShape(shape2)
}