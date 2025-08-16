import cats.data.{NonEmptyList, Validated, ValidatedNel}
import cats.implicits.* // to make .toValidated available
import scala.util.Try

object Main_ValidatedNel_2 :

  def main(args: Array[String]): Unit =

    println(s"""args="${args.mkString(" ")}"""")

    val result: String =
      divide(args)
        .valueOr(handleErrors)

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

  def handleErrors(throwables: NonEmptyList[Throwable]): String =
    throwables.toList.map :
      case e: IndexOutOfBoundsException =>
        s"ERROR: An expected input parameters was missing: $e."
      case e: NumberFormatException =>
        s"ERROR: An input parameter was not an integer: $e."
      case e: IllegalArgumentException if e.getMessage == "second argument is zero" =>
        s"ERROR: The second input parameter was zero."
      case e =>
        s"UNEXPECTED ERROR: $e."
    match
      case errorMessages =>
        s"""\n\tThere were one or more errors in the input parameters:\n\t\t${errorMessages.mkString("\n\t\t")}"""