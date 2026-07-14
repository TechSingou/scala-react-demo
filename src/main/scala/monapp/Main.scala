package monapp

import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._

object Main {

// Model
  case class Profile(
      name: String,
      job: String,
      age: Int
  )

  // TagMod
  // def div(elements: TagMod*

  // use of render_P, renderStatic/render
  // If no props then use renderStatic/render; else then use render_P

  val ProfileCardComponent = ScalaComponent
    .builder[Profile]("ProfileCard")
    .render_P(profile =>
      <.div(
        ^.className := "container",
        <.h2(profile.name),
        <.p(profile.job),
        <.small(s"${profile.age} ans")
      )
    )
    .build

  val singou = Profile(name = "Singou", job = "Developpeur Scala", age = 27)
  val fatou = Profile(name = "Fatou", job = "UX Designer", age = 24)

  val MainLayout = ScalaComponent
    .builder[Unit]("MainLayout")
    .render(_ =>
      <.div(
        ^.className := "app-container",
        <.p("------------------------------------------------"),
        ProfileCardComponent(singou),
        <.p("------------------------------------------------"),
        ProfileCardComponent(fatou),
        <.p("------------------------------------------------")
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
