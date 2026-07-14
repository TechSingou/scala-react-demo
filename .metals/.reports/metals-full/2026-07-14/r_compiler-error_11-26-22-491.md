error id: 7FB8F92DE54DE5D94621BBB186345C7D
file://<HOME>/Documents/Scala%20&%20Play%20Review/scalajs-react-demo/src/main/scala/monapp/Main.scala
### java.lang.IndexOutOfBoundsException: -1

occurred in the presentation compiler.



action parameters:
offset: 231
uri: file://<HOME>/Documents/Scala%20&%20Play%20Review/scalajs-react-demo/src/main/scala/monapp/Main.scala
text:
```scala
package monapp

import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._

object Main {

  // TagMod
  def div(elements:TagMod*)

  val ComponentText = ScalaComponent
    .builder[String](@@)

  // Un composant simple avec des propriétés (Props)
  val TitleComponent = ScalaComponent
    .builder[String]("Title")
    .render_P(titleText => <.h1(titleText))
    .build

  val HelloComponent = ScalaComponent
    .builder[String]("HelloMessage")
    .render_P(name => <.div(s"Bonjour, $name depuis Scala.js et Vite !"))
    .build

  // Un composant avec un état local (State) pour l'interactivité
  val CounterComponent = ScalaComponent
    .builder[Unit]("Counter")
    .initialState(0) // Etat initial à 0
    .renderS(($, state) =>
      <.div(
        <.p(s"Compteur actuel : $state"),
        <.button(
          ^.onClick --> $.modState(_ + 1), // Incrémentation au clic
          "Incrémenter"
        )
      )
    )
    .build

  val MainLayout = ScalaComponent
    .builder[Unit]("MainLayout")
    .render(_ =>
      <.div(
        ^.className := "app-container",
        TitleComponent("Ma Super Application"),
        HelloComponent("Développeur"),
        <.hr, // Ligne de séparation HTML
        CounterComponent()
      )
    )
    .build

  def main(args: Array[String]): Unit = {
    val container =
      dom.document.getElementById("root")

    val root =
      ReactDOMClient.createRoot(container)

    // On affiche le composant parent qui contient tous les autres
    root.render(MainLayout())
  }

}

```


presentation compiler configuration:
Scala version: 3.3.7-bin-nonbootstrapped
Classpath:
<HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala3-library_3/3.3.7/scala3-library_3-3.3.7.jar [exists ], <HOME>/.cache/coursier/v1/https/repo1.maven.org/maven2/org/scala-lang/scala-library/2.13.16/scala-library-2.13.16.jar [exists ]
Options:





#### Error stacktrace:

```
scala.collection.LinearSeqOps.apply(LinearSeq.scala:129)
	scala.collection.LinearSeqOps.apply$(LinearSeq.scala:128)
	scala.collection.immutable.List.apply(List.scala:79)
	dotty.tools.dotc.util.Signatures$.applyCallInfo(Signatures.scala:244)
	dotty.tools.dotc.util.Signatures$.computeSignatureHelp(Signatures.scala:101)
	dotty.tools.dotc.util.Signatures$.signatureHelp(Signatures.scala:88)
	dotty.tools.pc.SignatureHelpProvider$.signatureHelp(SignatureHelpProvider.scala:46)
	dotty.tools.pc.ScalaPresentationCompiler.signatureHelp$$anonfun$1(ScalaPresentationCompiler.scala:498)
	scala.meta.internal.pc.CompilerAccess.withSharedCompiler(CompilerAccess.scala:149)
	scala.meta.internal.pc.CompilerAccess.withNonInterruptableCompiler$$anonfun$1(CompilerAccess.scala:133)
	scala.meta.internal.pc.CompilerAccess.onCompilerJobQueue$$anonfun$1(CompilerAccess.scala:210)
	scala.meta.internal.pc.CompilerJobQueue$Job.run(CompilerJobQueue.scala:153)
	java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1144)
	java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:642)
	java.base/java.lang.Thread.run(Thread.java:1583)
```
#### Short summary: 

java.lang.IndexOutOfBoundsException: -1