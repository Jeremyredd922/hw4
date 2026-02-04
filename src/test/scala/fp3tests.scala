import org.scalatest.*
import org.scalatest.prop.TableDrivenPropertyChecks.*
import org.scalatest.matchers.`should`.Matchers
import org.scalatest.AppendedClues

class fp3tests extends UnitSpec with Matchers with AppendedClues:
  val EX : Map[Int, Tag] = 
    (for i <- (1 to 20).toList yield {
      object T extends Tag ("fp3ex%02d".format (i))
      (i, T)
    }).toMap

  import fp3.*

  
  property ("EX01 - append", EX (1)) {
    assert (append ((1 to 5).toList, (6 to 10).toList) === (1 to 10).toList)
    assert (append ((1 to 5).toList,              Nil) === (1 to 5).toList)
    assert (append (            Nil,              Nil) === Nil)
    assert (append (            Nil, (6 to 10).toList) === (6 to 10).toList)
  }

  property ("EX02 - flatten", EX (2)) {
    assert (flatten (List ((1 to 5).toList, (6 to 10).toList, (11 to 15).toList)) === (1 to 15).toList)
    assert (flatten (Nil) === Nil)
    assert (flatten (List ((1 to 5).toList)) === (1 to 5).toList)
    assert (flatten (List ((1 to 5).toList, (6 to 10).toList)) === (1 to 10).toList)
  }
  
  property ("EX03 - find", EX (9)) {
    assert (find (_ >= 5, List (4, 6, 8, 5)) === 6)
    assert (find (_ >= 7, List (4, 6, 8, 5)) === 8)
    assert (find (_ >= 4, List (4, 6, 8, 5)) === 4)
    a [NoSuchElementException] `should` be thrownBy ( find (_ >= 9, List(4, 6, 8, 5) ) )
  }

  val test2 = List (1,1,2,3,3,3,4,4,5,6,7,7,8,9,2,2,2,9)

  property ("EX04 - delete1", EX (4)) {
    assert (delete1 (1, Nil) === Nil)
    assert (delete1 ("the", List ("the","the","was","a","product","of","the","1980s")) === List ("was","a","product","of","1980s"))
  }

  property ("EX05 - delete2", EX (5)) {
    assert (delete2 (1, Nil) === Nil)
    assert (delete2 ("the", List ("the","the","was","a","product","of","the","1980s")) === List ("was","a","product","of","1980s"))
  }

  property ("EX06 - delete3", EX (6)) {
    assert (delete3 (1, Nil) === Nil)
    assert (delete3 ("the", List ("the","the","was","a","product","of","the","1980s")) === List ("was","a","product","of","1980s"))
  }

  property ("EX07 - removeDupes1", EX (7)) {
    assert (removeDupes1 (Nil) === Nil)
    assert (removeDupes1 (test2) === List (1,2,3,4,5,6,7,8,9,2,9))
  }

  property ("EX08 - removeDupes2", EX (8)) {
    assert (removeDupes2 (Nil) === Nil)
    assert (removeDupes2 (test2) === List ((2,1),(1,2),(3,3),(2,4),(1,5),(1,6),(2,7),(1,8),(1,9),(3,2),(1,9)))
  }

  property ("EX09 - splitAt", EX (9)) {
    assert (splitAt (7, (1 to 15).toList) === ((1 to 7).toList, (8 to 15).toList))
    assert (splitAt (1, (1 to 15).toList) === ((1 to 1).toList, (2 to 15).toList))
    assert (splitAt (0, (1 to 15).toList) === (List (), (1 to 15).toList))
    assert (splitAt (-1, (1 to 15).toList) === (List (), (1 to 15).toList))
    assert (splitAt (15, (1 to 15).toList) === ((1 to 15).toList, List ()))
    assert (splitAt (16, (1 to 15).toList) === ((1 to 15).toList, List ()))
  }

  property ("EX10 - allDistinct", EX (10)) {
    assert (allDistinct (Nil) === true)
    assert (allDistinct (List (1,2,3,4,5)) === true)
    assert (allDistinct (List (1,2,3,4,5,1)) === false)
    assert (allDistinct (List (1,2,3,2,4,5)) === false)
  }

  property ("BONUS EXERCISE - parallelMap", EX (11)) {
    val list = (1 to 50).toList
    val f: Int=>Int = _ * 2 
    val (result, steps) = parallelMap(list, f)
    result `should` be (list.map(f))
    // no plain map sequential from left
    val seq = list.map(e => (e, f(e)))
    steps `should` not contain theSameElementsInOrderAs (seq)    
    // no plain map sequential from right
    steps `should` not contain theSameElementsInOrderAs (seq.reverse)    
    steps.length `should` be (seq.length)
    steps.toSet `should` contain allElementsOf seq.toSet
  }

end fp3tests
  