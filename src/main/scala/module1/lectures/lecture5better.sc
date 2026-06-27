import scala.annotation.tailrec


// the previous version of this method is not good enough
// the reason has to do with how floating-point numbers are represented in memory
// for big numbers, the gap between one representable number and the next one is very big, and it can
// become larger than our fixed tolerance, therefore the absolute difference between 2 such large numbers
// will, at one point, never be able to become smaller than the tolerance
// for small numbers, it's quite the opposite, as numbers get closer to 0, the gaps between representable
// numbers becomes very tiny, and because the tolerance is much bigger relative to the numbers, it can trigger
// an early termination, since the absolute difference between these 2 small numbers is very small
// one sufficient fix is to scale the tolerance by the absolute value of whichever number is bigger - this way,
// 1. isApproxEq(y, x) behaves the same as isApproxEq(x, y)
// 2. avoids scaling with 0 in case x or y is 0, leading to an impossible inequation: Math.abs(x - y) < 0
// 3. it's safer to scale to the larger number for some (unknown to me) reasons

def isApproxEq(x: Double, y: Double, e: Double = 1e-15): Boolean =
  Math.abs(x - y) <= e * Math.max(Math.abs(x), Math.abs(y))


def isAlmostSquare(x: Double, y: Double): Boolean =
  isApproxEq(x, y / x)

def newtonImprove(x: Double, y: Double): Double =
  (x + y / x) / 2

@tailrec
def sqrtIter(x0: Double, x: Double): Double =
  if isAlmostSquare(x0, x) then x0
  else sqrtIter(newtonImprove(x0, x), x)

def sqrt(x: Double): Double =
  val guess: Double = 1
  sqrtIter(guess, x)

sqrt(16 * 16)
sqrt(17 * 17)
sqrt(50 * 50)

// big numbers work now
sqrt(19239)
sqrt(192399319f)

sqrt(1e-20)

