import scala.concurrent.ExecutionContext.Implicits.global
import scala.concurrent.duration.Duration
import scala.concurrent.{Await, Future}
import cats.implicits.* // to make handleErrorWith available

object Main_Future_2 :

  def main(args: Array[String]): Unit =

    println(s"""args="${args.mkString(" ")}"""")

    val result: Future[String] =
      Await.ready(
        divide(args)
          .handleErrorWith(handle)
        ,
        Duration.Inf
      )

    println(s"result=$result")

  def divide(args: Array[String]): Future[String] =
    for
      firstArgument <- Future(args(0))
      secondArgument <- Future(args(1))
      dividend <- Future(firstArgument.toInt)
      divisor  <- Future(secondArgument.toInt)
      quotient <- Future(dividend / divisor)
    yield s"$dividend / $divisor = $quotient"