import cats.implicits.* // to make handleErrorWith available
import scala.util.Try

object Main_Try_2_b:

  def main(args: Array[String]): Unit =

    println(s"""args="${args.mkString(" ")}"""")

    val result: Try[String] =
      divide(args)
        .handleErrorWith(handle)

    println(s"result=$result")

  def divide(args: Array[String]): Try[String] =
    for
      firstArgument <- Try(args(0))
      secondArgument <- Try(args(1))
      dividend <- Try(firstArgument.toInt)
      divisor  <- Try(secondArgument.toInt)
      quotient <- Try(dividend / divisor)
    yield s"$dividend / $divisor = $quotient"