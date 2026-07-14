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
        <.p(profile.name),
        <.p(profile.job),
        <.p(s"${profile.age} ans")
      )
    )
    .build

  val MainLayout = ScalaComponent
    .builder[Unit]("MainLayout")
    .render(_ =>
      <.div(
        ^.className := "app-container",
        <.p("------------------------------------------------"),
        ProfileCardComponent(Profile("Singou", "Developpeur Scala", 27)),
        <.p("------------------------------------------------"),
        ProfileCardComponent(Profile("Fatou", "UX Designer", 24)),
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
