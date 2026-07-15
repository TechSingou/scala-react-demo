package monapp

import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._

object Main {

  case class State(
      currentName: String
  )

  val ParentComponent = ScalaComponent
    .builder[Unit]("ParentComponent")
    .initialState(State(currentName = "Singou"))
    .renderS(($, state) =>
      <.div(
        <.h3(s"Nom actuel : "),
        <.p(state.currentName),
        ChangeNameButton(() => $.modState(_.copy(currentName = "Fatou")))
      )
    )
    .build

  val ChangeNameButton = ScalaComponent
    .builder[() => Callback]("ChangeNameButton")
    .render_P(callback =>
      <.button(
        ^.onClick --> callback(),
        "Changer le nom"
      )
    )
    .build

  val MainLayout = ScalaComponent
    .builder[Unit]("MainLayout")
    .render(_ =>
      <.div(
        ^.className := "app-container",
        <.h2("Todo App"),
        ParentComponent()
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

/** NOTES *** */

// TagMod
// def div(elements: TagMod*

// use of render_P, renderStatic/render
// If no props then use renderStatic/render; else then use render_P

// use of .ctor : to build an instance of a component with it props.
// use of .zipWithIndex : To transform an item of a list int a pair (item,index)
// case (profile, index) is destructuring to leverage pattern matching
