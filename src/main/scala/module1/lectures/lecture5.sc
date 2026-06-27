import scala.annotation.tailrec


def isApproxEq(x: Double, y: Double, e: Double = 1e-15): Boolean =
  Math.abs(x - y) <= e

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

// big numbers will run into an infinite loop
//sqrt(19239)

// very small numbers will cause early termination
sqrt(144e-20)

