import cats.ApplicativeError

def handle[F[_]](using ae: ApplicativeError[F,Throwable]): Throwable => F[String] = e =>
  ae.pure(s"There is an error in the input arguments: $e")

def recover[F[_]](using ae: ApplicativeError[F,Throwable]): PartialFunction[Throwable, F[String]] =
  case _ : IndexOutOfBoundsException =>
    ae.pure("ERROR: One or both of the expected input parameters was missing.")
  case _ : NumberFormatException =>
    ae.pure("ERROR: One or both of the input parameters was not an integer.")
  case e : ArithmeticException if e.getMessage == "/ by zero" =>
    ae.pure("ERROR: The second input parameter was zero.")
