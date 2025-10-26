import kotlin.math.pow
import kotlin.math.sqrt

class Point(x1: Double, y1: Double, x2: Double , y2: Double , x3: Double , y3: Double){
    val x1 = x1
    val y1 = y1
    val x2 = x2
    val y2 = y2
    val x3 = x3
    val y3 = y3

    val D = x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2)
    val xcent = 1/2 * D * ((x1.pow(2) + y1.pow(2))*(y2-y3)+(x2.pow(2)+y2.pow(2))*(y3-y1)+(x3.pow(2)+y3.pow(2))*(y1-y2))
    val ycent = 1/2 * D * ((x1.pow(2)+y1.pow(2)*(x3-x2)+(x2.pow(2)+y2.pow(2))*(x1-x3)+(x3.pow(2)+y3.pow(2))*(x2-x1)))

}