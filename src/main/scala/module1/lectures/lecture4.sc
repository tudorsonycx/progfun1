import scala.annotation.tailrec

def andCBN(x: => Boolean, y: => Boolean): Boolean =
  if x then y
  else x

def orCBN(x: => Boolean, y: => Boolean): Boolean =
  if x then x
  else y

@tailrec
def loop: Boolean = loop

val andTrue: Boolean = andCBN(1 > 0, 3 < 4)
val andFalse1: Boolean = andCBN(1 > 0, 3 >= 4)
val andFalse2: Boolean = andCBN(2 < 0, loop)
val andFalse3: Boolean = andCBN(!(3 == 3), false)

val orFalse: Boolean = orCBN(false, 1 < 0)
val orTrue1: Boolean = orCBN(true, loop)
val orTrue2: Boolean = orCBN(true, false)
val orTrue3: Boolean = orCBN(0 != 0, true)
