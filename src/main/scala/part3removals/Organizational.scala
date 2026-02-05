package part3removals

object Organizational {

  val aList: POList[Int] = List(1, 2, 3)
  val scala = aPackageLevelValue // can use values or methods from the package object without import
  aPackageLevelMethod()

  val favLang = "Scala 3" // This is visible inside the package anyway i.e the package object not actually needed

}
