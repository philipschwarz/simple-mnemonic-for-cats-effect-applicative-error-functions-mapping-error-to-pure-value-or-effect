import cats.effect.IO
import cats.effect.unsafe.implicits.global

import cats.implicits.catsSyntaxApplicativeError // to make recoverWith available

object Main_IO_3:

  def main(args: Array[String]): Unit = {

    println(s"""args="${args.mkString(" ")}"""")

    val result: IO[String] =
      divide(args)
        .recoverWith(recover)

    println(s"result=${result.unsafeRunSync()}")
  }

  def divide(args: Array[String]): IO[String] =
    for
      firstArgument <- IO(args(0))
      secondArgument <- IO(args(1))
      dividend <- IO(firstArgument.toInt)
      divisor  <- IO(secondArgument.toInt)
      quotient <- IO(dividend / divisor)
    yield s"$dividend / $divisor = $quotient"