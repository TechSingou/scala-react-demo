package monapp

import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._

object Main {

  case class AccountState(
      balance: Int
  )

  private val DepositAmount = 100
  private val WithdrawAmount = 50

  val BankAccountComponent = ScalaComponent
    .builder[Unit]("BankAccount")
    .initialState(
      AccountState(
        balance = 1000
      )
    )
    .renderS(($, state) =>
      <.div(
        <.h4("Compte Bancaire"),
        <.p(s"Solde: ${state.balance}"),
        <.hr(),
        <.button(
          ^.className := "btn-retirer",
          ^.disabled := state.balance < 50,
          // par convention en scala quand une fonction est le dernier argument, on peut remplacer les parenthèses par des accolades
          // ^.onClick --> $.modState(state =>
          // state.copy(
          // balance = state.balance - 50
          ^.onClick --> $.modState { state =>
            state.copy(
              balance = state.balance - WithdrawAmount
            )
          },
          "Rétirer 50"
        ),
        <.button(
          // par convention en scala quand une fonction est le dernier argument, on peut remplacer les parenthèses par des accolades
          // ^.onClick --> $.modState(state =>
          //  state.copy(
          //    balance = state.balance + 100
          //  )
          ^.onClick --> $.modState { state =>
            state.copy(
              balance = state.balance + DepositAmount
            )
          },
          "Déposer 100"
        )
      )
    )
    .build

  val MainLayout = ScalaComponent
    .builder[Unit]("MainLayout")
    .render(_ =>
      <.div(
        ^.className := "app-container",
        <.h2("Bienvenue dans mon app bancaire"),
        BankAccountComponent()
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
