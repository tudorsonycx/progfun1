def testCBV(x: Int, y: Int): Int = x * x

def testCBN(x: => Int, y: => Int): Int = x * x

// same number of reductions
testCBV(2, 3)
testCBN(2, 3)

// CBN has 2 reductions, since its x argument is evaluated twice
testCBV(3 + 4, 8)
testCBN(3 + 4, 8)

// CBN has 0 reductions, since its y parameter is not used in the body of the function
testCBV(7, 2 * 4)
testCBN(7, 2 * 4)

// same number of reductions
testCBV(3 + 4, 2 * 4)
testCBN(3 + 4, 2 * 4)