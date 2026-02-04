name := "CPL"

version := "1.0"

scalaVersion := "3.3.6"

scalacOptions ++= Seq(
  "-encoding", "UTF-8", // Character encoding used by source files.
  "-deprecation",       // Emit warning and location for usages of deprecated APIs.
  "-feature",           // Emit warning and location for usages of features that should be imported explicitly.
  "-unchecked",         // Enable additional warnings where generated code depends on assumptions.
  "-new-syntax",        // Require `then` and `do` in control expressions.
  "-source:future",
  "-Xfatal-warnings",
)

Test / scalacOptions += "-language:adhocExtensions"

libraryDependencies += "org.scalatest" %% "scalatest" % "3.2.19" % Test

libraryDependencies += "org.scala-lang.modules" %% "scala-parallel-collections" % "1.2.0"

// GraalVM: JS, Python, R, ...
libraryDependencies += "org.graalvm.polyglot" % "polyglot" % "24.2.2"
libraryDependencies += "org.graalvm.polyglot" % "js" % "24.2.2"
libraryDependencies += "org.graalvm.polyglot" % "python" % "24.2.2"
