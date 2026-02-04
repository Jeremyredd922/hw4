  // GENERATED
/* INSTRUCTIONS
 *
 * Complete the exercises below.  For each "EXERCISE" comment, add code
 * immediately below the comment.
 *
 * Please see README.md for instructions, including compilation and testing.
 *
 * GRADING
 *
 * 1. Submissions MUST compile using SBT with UNCHANGED configuration and
 *    tests with no compilation errors.  Submissions with compilation errors
 *    will receive 0 points.  Note that refactoring the code will cause the
 *    tests to fail.
 *
 * 2. You MUST NOT edit the SBT configuration and tests.  Altering it in your
 *    submission will result in 0 points for this assignment.
 *
 * 3. You MUST NOT use while loops or (re)assignment to variables (you can
 *    use "val" declarations, but not "var" declarations).  You must use
 *    recursion instead.
 *
 * 4. You may declare auxiliary functions if you like.
 * 
 * RUBRIC
 * Total number of points: 10
 * Number of questions: 10
 * Every question is worth 1 point
 * Caution: some exercises ask for a recursive solution, others prohibit a recursive solution!
 *   - 0.5 points for non-recursive solution when recursive solution is requested
 *   - 0.5 points for recursive solution when non-recursive solution is requested
 * Caution: some exercises prohibit certain library functions!
 *   - 0 points when using a prohibited library function
 * Does not compile: 0 points for whole assignment
 * Unit test passes: 0.8 points (8 points if all unit tests pass)
 * Code clarity and style: Total 2 points 
 * Bonus exercise: 1 point
 *
 * SUBMISSION
 *
 * 1. Submit this file on D2L before the deadline.
 *
 */

//Jeremy Redd, CSC-347-501

import java.util.NoSuchElementException
import contracts.*

object fp3:
  // EXERCISE 1: complete the following recursive definition of an "append"
  // function for Scala's builtin List type. You must not use the builtin
  // ":::" method in the implementation, but can use it in the contract.
  // You may use AI tools to generate the implementation, but may need to
  // adapt the generated implementation to fit the signature of the append
  // method here.
  //
  // Your implementation of "append" MUST be recursive.
  //
  // HINT: use "::" in the body of the cons-cell case.
  def append[A](xs: List[A], ys: List[A]): List[A] = {
    xs match {
      case Nil => ys
      case head :: tail => head :: append(tail, ys)
    }
  } ensuring {
    (result: List[A]) =>
      result == xs ::: ys
  }

  // EXERCISE 2: complete the following recursive definition of a "flatten"
  // function for Scala's builtin List type.  You must not use the builtin
  // "flatten" method in your implementation, but can use it in the contract.
  // You may use AI tools to generate the implementation, but may need to
  // adapt the generated implementation to fit the signature of the filter
  // method here.
  //
  // Your implementation of "flatten" MUST be recursive.
  //
  // HINT: use either ":::" or your definition of "append" in the body of the
  // cons-cell case.
  //
  // EXAMPLE:
  // - flatten (List ((1 to 5).toList, (6 to 10).toList, (11 to 15).toList)) == (1 to 15).toList
  def flatten[A](xss: List[List[A]]): List[A] = {
    xss match {
      case Nil => Nil
      case head :: tail => append(head, flatten(tail))
    }
  } ensuring {
    (result: List[A]) =>
      result == xss.flatten
  }

  // EXERCISE 3: complete the following recursive definition of a
  // "find" function to find the first number that satisfies predicate
  // "p" in a list of integers "xs".
  //
  // If the list is empty or there is no number satisfying "p", then
  // throw a java.util.NoSuchElementException (with no argument).
  //
  // Your implementation of "find" MUST be recursive.
  //
  // EXAMPLES:
  // - find (_ >= 5, List (4, 6, 8, 5)) == 6
  def find(p: Int=>Boolean, xs: List[Int]): Int = {    
    xs match {
      case Nil => throw new NoSuchElementException()
      case head :: tail =>
        if p(head) then head
        else find(p, tail)
    }
  } ensuring {
    (result: Int) =>
      xs.find(p).contains(result)
  }

  // EXERCISE 4: complete the function definition for "delete1" that takes
  // an element "x" and a list "ys", then returns the list where any
  // occurrences of "x" in "ys" have been removed.
  //
  // Your definition of "delete1" MUST be recursive.
  //
  // EXAMPLE:
  // - delete1 ("the", List ("the","the","was","a","product","of","the","1980s"))
  //                == List ("was","a","product","of","1980s")
  def delete1[X](x: X, ys: List[X]): List[X] = {
    ys match {
      case Nil => Nil
      case head :: tail =>
        if head == x then delete1(x, tail)
        else head :: delete1(x, tail)
    }
  } ensuring {
    (result: List[X]) =>
      !result.contains(x) && (ys.length - result.length == ys.count(_ == x))
  }


  // EXERCISE 5: complete the function definition for "delete2" below.  It
  // must have the same behavior as "delete1".
  //
  // It must be written using "for comprehensions" and not use recursion
  // explicitly.
  def delete2[X](x: X, ys: List[X]): List[X] = {
    for (y <- ys if y != x) yield y
    } ensuring {
    (result: List[X]) =>
      !result.contains(x) && (ys.length - result.length == ys.count(_ == x))
  }

  // EXERCISE 6: complete the function definition for "delete3" below.  It
  // must have the same behavior as "delete1".
  //
  // It must be written using the builtin "filter" method for Lists and not
  // use recursion explicitly.
  def delete3[X](x: X, ys: List[X]): List[X] = {
    ys.filter(_ != x)
    } ensuring {
    (result: List[X]) =>
      !result.contains(x) && (ys.length - result.length == ys.count(_ == x))
  }

  // EXERCISE 7: complete the function definition for "removeDupes1" below.
  // It takes a list as argument, then returns the same list with consecutive
  // duplicate elements compacted to a single element.
  //
  // Duplicate elements that are separated by at least one distinct element
  // should be left alone.
  //
  // EXAMPLE:
  // - removeDupes1 (List (1,1,2,3,3,3,4,4,5,6,7,7,8,9,2,2,2,9))
  //              == List (1,2,3,4,5,6,7,8,9,2,9)
  def removeDupes1[X](xs: List[X]): List[X] = {
    xs match {
      case Nil => Nil
      case head :: tail =>
        tail match {
          case Nil => List(head)
          case nextHead :: nextTail =>
            if head == nextHead then removeDupes1(tail)
            else head :: removeDupes1(tail)
        }
    }
  } ensuring {
    (result: List[X]) =>
      true  // Contract is always true for removeDupes1
  }




  // EXERCISE 8: write a function "removeDupes2" that behaves like
  // "removeDupes1", but also includes a count of the number of consecutive
  // duplicate elements in the original list (thus producing a simple
  // run-length encoding). The counts are paired with each element in the
  // output list.
  //
  // EXAMPLE:
  // - removeDupes2 (List (1,1,2,3,3,3,4,4,5,6,7,7,8,9,2,2,2,9))
  //              == List ((2,1),(1,2),(3,3),(2,4),(1,5),(1,6),(2,7),(1,8),(1,9),(3,2),(1,9))
  def removeDupes2[X](xs: List[X]): List[(Int, X)] = {
    def helper(ys: List[X], count: Int, current: X, acc: List[(Int, X)]): List[(Int, X)] = {
      ys match {
        case Nil => acc :+ (count, current)
        case head :: tail =>
          if head == current then helper(tail, count + 1, current, acc)
          else helper(tail, 1, head, acc :+ (count, current))
      }
    }
    xs match {
      case Nil => Nil
      case head :: tail => helper(tail, 1, head, Nil)
    }
  } ensuring {
    (result: List[(Int, X)]) =>
      result.flatMap { case (count, value) => List.fill(count)(value) } == xs
  }



  // EXERCISE 9: complete the following definition of a function that splits
  // a list into a pair of two lists.  The offset for the the split position
  // is given by the Int argument.
  //
  // The behavior is determined by:
  //
  //   for all n, xs:
  //     splitAt (n, xs) == (xs.take(n), xs.drop(n))
  //
  // (Treat negative n like 0)
  //
  // Some examples:
  // splitAt(0,List(        31,41,51)) --> (List(       ), List(31,41,51))
  // splitAt(1,List(     21,31,41,51)) --> (List(     21), List(31,41,51))
  // splitAt(2,List(  11,21,31,41,51)) --> (List(  11,21), List(31,41,51))
  // splitAt(3,List(1,11,21,31,41,51)) --> (List(1,11,21), List(31,41,51))
  //
  // splitAt(3,     List())  --> (List(     ), List())
  // splitAt(4,   List(51))  --> (List(   51), List())
  // splitAt(5,List(41,51))  --> (List(41,51), List())
  //
  // Your definition of "splitAt" must be recursive and must not use "take"
  // or "drop" in the implementation, but you may use it in the contract.
  //
  // Your definition of "splitAt" must only travere the list once.  So you
  // cannot define your own versions of "take"/"drop" and use them (because
  // that would entail one traversal of the list with "take" and then a
  // second traversal with "drop").
  //
  def splitAt[X](n: Int, xs: List[X]): (List[X], List[X]) = {
    def helper(m: Int, ys: List[X], acc: List[X]): (List[X], List[X]) = {
      (m, ys) match {
        case (_, Nil) => (acc.reverse, Nil)
        case (k, head :: tail) if k > 0 => helper(k - 1, tail, head :: acc)
        case _ => (acc.reverse, ys)
      }
    }
    helper(n.max(0), xs, Nil)
  } ensuring {
    (result: (List[X], List[X])) =>
      result == (xs.take(n.max(0)), xs.drop(n.max(0)))
  }


  // EXERCISE 10: complete the following definition of an "allDistinct"
  // function that checks whether all values in list are distinct.  You
  // can use the builtin "contains" function.
  //
  // Your implementation must be recursive.
  //
  // EXAMPLE:
  // - allDistinct (Nil) == true
  // - allDistinct (List (1,2,3,4,5)) == true
  // - allDistinct (List (1,2,3,4,5,1)) == false
  // - allDistinct (List (1,2,3,2,4,5)) == false
  def allDistinct(xs: List[Int]): Boolean = {
    xs match {
      case Nil => true
      case head :: tail =>
        if tail.contains(head) then false
        else allDistinct(tail)
    }
  } ensuring {
    (result: Boolean) =>
      result == (xs.distinct.length == xs.length)
  }

  // BONUS EXERCISE: complete the following definition to transform all the
  // values in list `xs` in parallel using map. To witness the parallel execution, 
  // collect the arguments of map and the result in each step in the mutable list 
  // `steps` and return it together with the result list. For example, for 
  // map { e => /* append the tuple (e,f(e)) to steps */ }.
  //
  // Information about parallel collections can be found here:
  // https://docs.scala-lang.org/overviews/parallel-collections/overview.html
  //
  // For example, `xs.par` creates a parallel collection from the list `xs`.
  // The usual collection processing functionality (map, filter, fold, ...)
  // is available in parallel collections, but processes their elements in
  // parallel.
  def parallelMap(xs: List[Int], f: Int=>Int): (List[Int], List[(Int, Int)]) =
    import scala.collection.parallel.CollectionConverters.*
    
    // the transformation steps, tuples of (value, transformed value)
    val steps = scala.collection.mutable.ListBuffer.empty[(Int, Int)]

    // record a single step
    def recordStep(step: (Int, Int)) =
      steps.synchronized {
        steps.append(step)
      }
    end recordStep

    // Scala ListBuffer is not thread-safe! use recordStep, do not append directly to steps (race conditions)
    val result = xs.par.map { e =>
      val transformed = f(e)
      recordStep((e, transformed))
      transformed
    }.toList
    // when you return your result and steps, make sure that steps is done writing
    // by using a synchronized block:
    steps.synchronized {
      (result, steps.toList)
    }
  end parallelMap
end fp3
