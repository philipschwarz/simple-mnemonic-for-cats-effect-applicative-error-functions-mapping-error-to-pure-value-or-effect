import cats.implicits.* // to make recoverWith available
import scala.util.Try

object Main_Either_3:

  type ErrorOr[A] = Either[Throwable, A]

  def main(args: Array[String]): Unit = {

    println(s"""args="${args.mkString(" ")}"""")

    val result: ErrorOr[String] =
      divide(args)
        .recoverWith(recover)

    println(s"result=$result")
  }

  def divide(args: Array[String]): ErrorOr[String] =
    for
      firstArgument <- Try(args(0)).toEither
      secondArgument <- Try(args(1)).toEither
      dividend <- Try(firstArgument.toInt).toEither
      divisor  <- Try(secondArgument.toInt).toEither
      quotient <- Try(dividend / divisor).toEither
    yield s"$dividend / $divisor = $quotient"