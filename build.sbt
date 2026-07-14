import org.scalajs.linker.interface.ModuleSplitStyle

enablePlugins(ScalaJSPlugin)

name := "scalajs-react-demo"
scalaVersion := "3.3.3"

scalaJSUseMainModuleInitializer := true

scalaJSLinkerConfig ~= { _
  .withModuleKind(ModuleKind.ESModule)
  // Utilisation d'un membre valide du package ModuleSplitStyle
  .withModuleSplitStyle(ModuleSplitStyle.FewestModules) 
}

libraryDependencies ++= Seq(
  //"com.github.japgolly.scalajs-react" %%% "core" % "2.1.2",
  "com.github.japgolly.scalajs-react" %%% "core" % "4.0.0",
  "org.scala-js" %%% "scalajs-dom" % "2.8.0"
)
