error id: file://<HOME>/Documents/Scala%20&%20Play%20Review/scalajs-react-demo/src/main/scala/monapp/Main.scala:ScalaComponent.
file://<HOME>/Documents/Scala%20&%20Play%20Review/scalajs-react-demo/src/main/scala/monapp/Main.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -japgolly/scalajs/react/ScalaComponent.
	 -japgolly/scalajs/react/vdom/`html_<^`/ScalaComponent.
	 -ScalaComponent.
	 -scala/Predef.ScalaComponent.
offset: 721
uri: file://<HOME>/Documents/Scala%20&%20Play%20Review/scalajs-react-demo/src/main/scala/monapp/Main.scala
text:
```scala
package monapp

import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._

object Main {

  // TagMod
  // def div(elements: TagMod*

  val ProfileCardComponent = ScalaComponent
    .builder[Unit]("ProfileCard")
    .render_P(
      <.div(
        ^.className := "container",
        <.h2("Nom: Singou"),
        <.p("Métier: Developpeur Scala"),
        <.button(
          ^.onClick --> Callback.log("Merci !"),
          "Suivre"
        )
      )
    )
    .build

  // Un composant simple avec des propriétés (Props)
  val TitleComponent = ScalaComponent
    .builder[String]("Title")
    .render_P(titleText => <.h1(titleText))
    .build

  val HelloComponent = ScalaCompo@@nent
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
        CounterComponent(),
        ProfileCardComponent()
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


#### Short summary: 

empty definition using pc, found symbol in pc: 