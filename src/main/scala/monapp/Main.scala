package monapp

import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._

object Main {

// Model
  case class Profile(
      id: Int,
      name: String,
      job: String,
      age: Int
  )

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
            // ^.key := index, /// We should avoid using index as key with looping over an array
            ^.key := profile.id,
            ProfileCardComponent.ctor(profile),
            <.p("------------------------------------------------")
          )
        }
      )
    )
    .build

  val profiles = List(
    Profile(id = 1, name = "Singou", job = "Developpeur Scala", age = 27),
    Profile(id = 2, name = "Fatou", job = "UX Designer", age = 24),
    Profile(id = 3, name = "Moussa", job = "DevOps", 31),
    Profile(id = 4, name = "Awa", job = "Product Manager", 20)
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

/** NOTES *** */

// TagMod
// def div(elements: TagMod*

// use of render_P, renderStatic/render
// If no props then use renderStatic/render; else then use render_P

// use of .ctor : to build an instance of a component with it props.
// use of .zipWithIndex : To transform an item of a list int a pair (item,index)
// case (profile, index) is destructuring to leverage pattern matching
