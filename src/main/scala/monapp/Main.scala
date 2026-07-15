package monapp

import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._

object Main {

  case class FormState(
      name: String
  )

  case class LoginForm(
      email: String,
      password: String
  )

  val FormComponent = ScalaComponent
    .builder[Unit]("FormComponent")
    .initialState(FormState(name = ""))
    .renderS(($, state) =>
      <.div(
        <.h3("Bienvenue dans votre formulaire"),
        <.p("Nom : "),
        <.input(
          ^.value := state.name,
          ^.onChange ==> { (e: ReactEventFromInput) =>
            // The browser sends an event object instead of a raw String.
            // This gives access to the context of the event
            // (target, key pressed, modifiers, etc.), not only the current value.
            $.modState { oldState =>
              oldState.copy(
                name = e.target.value
              )
            }
          }
        ),
        <.p(s"Bonjour ${state.name} !")
      )
    )
    .build

  val LoginFormComponent = ScalaComponent
    .builder[Unit]("LoginForm")
    .initialState(LoginForm(email = "", password = ""))
    .renderS(($, state) => {
      val isValid = state.email.nonEmpty && state.password.nonEmpty
      <.div(
        <.h3("Formulaire login"),
        <.label("Email"),
        <.input(
          ^.tpe := "email",
          ^.value := state.email,
          ^.onChange ==> { (e: ReactEventFromInput) =>
            $.modState { oldState =>
              oldState.copy(
                email = e.target.value
              )
            }
          }
        ),
        <.label("Mot de passe"),
        <.input(
          ^.tpe := "password",
          ^.value := state.password,
          ^.onChange ==> { (e: ReactEventFromInput) =>
            $.modState { oldState =>
              oldState.copy(
                password = e.target.value
              )
            }
          }
        ),
        <.button(
          ^.disabled := !isValid,
          "Se connecter"
        ),
        <.p(
          ^.classSet(
            "success-message" -> isValid,
            "error-message" -> !isValid
          ),
          if (isValid) "Connexion prête"
          else "Veuillez remplir tous les champs."
        )
      )
    })
    .build

  val MainLayout = ScalaComponent
    .builder[Unit]("MainLayout")
    .render(_ =>
      <.div(
        ^.className := "app-container",
        <.h2("Todo App"),
        FormComponent(),
        LoginFormComponent()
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
// Backend contains the component logic. BackendScope gives access to props, state and lifecycle operations.
// $ is called backend scope, it gives us acces to the component ($.modState, $.setState, $.props,$.state)
// It a best practice to use case class as props to make the code easy to involve
// ScalaFnComponent creates React Function Components. It is the modern API inspired by React Hooks.
