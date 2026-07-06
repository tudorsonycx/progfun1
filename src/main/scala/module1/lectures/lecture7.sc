import scala.annotation.tailrec

def factorial(n: Int): Int =
  @tailrec
  def loop(n: Int, res: Int): Int =
    if n == 0 then res
    else loop(n - 1, res * n)

  loop(n, 1)

factorial(0)
factorial(1)
factorial(4)
factorial(10)
