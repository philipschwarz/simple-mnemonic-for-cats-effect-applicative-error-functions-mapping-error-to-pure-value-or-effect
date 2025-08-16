import scala.concurrent.ExecutionContext.Implicits.global
import scala.concurrent.duration.Duration
import scala.concurrent.{Await, Future}

object Main_Future_3:

  def main(args: Array[String]): Unit =

    println(s"""args="${args.mkString(" ")}"""")

    val result: Future[String] =
      Await.ready(
        divide(args)
          .recoverWith(recover)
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