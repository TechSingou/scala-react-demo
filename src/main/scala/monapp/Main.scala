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

  val ProfileListComponent = ScalaComponent
    .builder[List[Profile]]("ProfileList")
    .render_P(profiles =>
      <.div(
        <.p("------------------------------------------------"),
        profiles.zipWithIndex.toVdomArray { case (profile, index) =>
          <.div(
            ^.key := index,
            ProfileCardComponent.ctor(profile),
            <.p("------------------------------------------------")
          )
        }
      )
    )
    .build

  val profiles = List(
    Profile(name = "Singou", job = "Developpeur Scala", age = 27),
    Profile(name = "Fatou", job = "UX Designer", age = 24),
    Profile(name = "Moussa", job = "DevOps", 31),
    Profile(name = "Awa", job = "Product Manager", 20)
  )

  val MainLayout = ScalaComponent
    .builder[Unit]("MainLayout")
    .render(_ =>
      <.div(
        ^.className := "app-container",
        ProfileListComponent.ctor(profiles)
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
