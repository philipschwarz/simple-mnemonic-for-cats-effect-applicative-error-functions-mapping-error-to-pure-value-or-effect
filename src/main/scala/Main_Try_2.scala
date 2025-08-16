import cats.implicits.* // to make handleErrorWith available
import scala.util.{Success, Try} 

object Main_Try_2:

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

  def handle: Throwable => Try[String] = e =>
    Success(s"There is an error in the input arguments: $e")