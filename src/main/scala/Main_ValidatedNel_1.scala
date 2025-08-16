import cats.data.{NonEmptyList, Validated, ValidatedNel}
import cats.implicits.* // to make .toValidated available
import scala.util.Try

object Main_ValidatedNel_1 :

  def main(args: Array[String]): Unit =

    println(s"""args="${args.mkString(" ")}"""")

    val result: ValidatedNel[Throwable, String] =
      divide(args)

    println(s"result=$result")
  
  def divide(args: Array[String]): ValidatedNel[Throwable, String] =
    (Try(args(0)).toValidated.andThen { firstArgument =>
       Try(firstArgument.toInt).toValidated
     }.toValidatedNel,
     Try(args(1)).toValidated.andThen{ secondArgument =>
       Try(secondArgument.toInt).toValidated.andThen(n =>
         Validated.cond(n != 0, n, IllegalArgumentException("second argument is zero")))
     }.toValidatedNel
    ).mapN((dividend, divisor) => s"$dividend / $divisor = ${dividend / divisor}")
