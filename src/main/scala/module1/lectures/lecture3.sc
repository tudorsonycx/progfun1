import scala.annotation.tailrec

@tailrec
def loop: Int = loop

def firstCBV(x: Int, y: Int): Int = x

def firstCBN(x: Int, y: => Int) = x

// if a CBV evaluation terminates, CBN terminates as well
firstCBV(2, 3)
firstCBN(2, 3)

// the converse is not true
firstCBN(4, loop)
firstCBV(4, loop)