fun main() {
    fun main() {
        println("Введите координаты вершин треугольника:")

        println("X1: "); val x1 = readln().toDouble()
        println("Y1: "); val y1 = readln().toDouble()
        println("X2: "); val x2 = readln().toDouble()
        println("Y2: "); val y2 = readln().toDouble()
        println("X3: "); val x3 = readln().toDouble()
        println("Y3: "); val y3 = readln().toDouble()

        val point = Point(x1, y1, x2, y2, x3, y3)
        val radius = Radius(point.xcent, point.ycent, x1, y1)
        println("Координаты центра окружности = X=${point.xcent} , Y=${point.ycent}")
        println("Радиус окружности = ${Radius.length(point.xcent, point.ycent, x1, y1)}")
    }
}