error id: file://<HOME>/Documents/Scala%20&%20Play%20Review/scalajs-react-demo/src/main/scala/monapp/Main.scala:
file://<HOME>/Documents/Scala%20&%20Play%20Review/scalajs-react-demo/src/main/scala/monapp/Main.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -japgolly/scalajs/react/ReactDom.
	 -japgolly/scalajs/react/ReactDom#
	 -japgolly/scalajs/react/ReactDom().
	 -japgolly/scalajs/react/vdom/`html_<^`/ReactDom.
	 -japgolly/scalajs/react/vdom/`html_<^`/ReactDom#
	 -japgolly/scalajs/react/vdom/`html_<^`/ReactDom().
	 -japgolly/scalajs/react/reactdom/ReactDom.
	 -japgolly/scalajs/react/reactdom/ReactDom#
	 -japgolly/scalajs/react/reactdom/ReactDom().
	 -ReactDom.
	 -ReactDom#
	 -ReactDom().
	 -scala/Predef.ReactDom.
	 -scala/Predef.ReactDom#
	 -scala/Predef.ReactDom().
offset: 201
uri: file://<HOME>/Documents/Scala%20&%20Play%20Review/scalajs-react-demo/src/main/scala/monapp/Main.scala
text:
```scala
package monapp

import org.scalajs.dom
import japgolly.scalajs.react._
import japgolly.scalajs.react.vdom.html_<^._
// AJOUT DE L'IMPORT POUR LE SUPPORT REACT 18
import japgolly.scalajs.react.reactdom.@@ReactDom

object Main {

  // Définition d'un composant simple
  val HelloComponent = ScalaComponent.builder[String]("HelloMessage")
    .render_P(name => <.div(s"Bonjour, $name depuis Scala.js et Vite !"))
    .build

  def main(args: Array[String]): Unit = {
    // Cibler la div 'root' du fichier HTML
    val container = dom.document.getElementById("root")
    
     // CORRECTION REACT 18 : Utilisation de createRoot au lieu de renderIntoDOM
    val root = ReactDOM.createRoot(container)

    root.render(HelloComponent("Développeur"))
  }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: 