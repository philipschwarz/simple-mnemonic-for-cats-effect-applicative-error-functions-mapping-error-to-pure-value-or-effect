import scala.util.{Success, Try}

object Main_Try_3:

  def main(args: Array[String]): Unit =

    println(s"""args="${args.mkString(" ")}"""")

    val result: Try[String] =
      divide(args)
        .recoverWith(recover)

    println(s"result=$result")

  def divide(args: Array[String]): Try[String] =
    for
      firstArgument <- Try(args(0))
      secondArgument <- Try(args(1))
      dividend <- Try(firstArgument.toInt)
      divisor  <- Try(secondArgument.toInt)
      quotient <- Try(dividend / divisor)
    yield s"$dividend / $divisor = $quotient"

  def recover: PartialFunction[Throwable, Try[String]] =
    case _ : IndexOutOfBoundsException =>
      Success("ERROR: One or both of the expected input parameters was missing.")
    case _ : NumberFormatException =>
      Success("ERROR: One or both of the input parameters was not an integer.")
    case e : ArithmeticException if e.getMessage == "/ by zero" =>
      Success("ERROR: The second input parameter was zero.")
