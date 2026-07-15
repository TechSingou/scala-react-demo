# Scala.js-React - Notes d'apprentissage

> Auteur : Singou Dembele
> Début : Juillet 2026

---

# Introduction

Ce document regroupe toutes les notions que j'apprends au fur et à mesure de mon apprentissage de **Scala.js-React**.

L'objectif n'est pas uniquement de retenir la syntaxe, mais surtout de comprendre les concepts derrière React et Scala.js-React.

---

# Sommaire

- Les composants
- Les Props
- Le State
- Le VDOM
- TagMod
- Les différents `render`
- Callback
- Collections
- Pattern Matching
- Hooks
- Routing
- ...

---

# 1. Les composants

## Définition

Un composant représente une partie de l'interface utilisateur.

Exemples :

- Header
- Footer
- Sidebar
- ProfileCard
- TodoItem
- LoginForm

En React, toute l'application est composée de composants imbriqués.

```
App
│
├── Header
├── Sidebar
├── ProfileList
│      ├── ProfileCard
│      ├── ProfileCard
│      └── ProfileCard
└── Footer
```

---

## Création

```scala
val ProfileCard =
  ScalaComponent
    .builder[Unit]("ProfileCard")
    .renderStatic(
      <.div(
        "Bonjour"
      )
    )
    .build
```

---

## builder[T]

Le type passé au builder représente le type des **Props**.

Exemple :

```scala
.builder[Unit]
```

Le composant ne reçoit aucune propriété.

```scala
.builder[String]
```

Le composant reçoit une String.

```scala
.builder[Profile]
```

Le composant reçoit un objet Profile.

```scala
.builder[List[Profile]]
```

Le composant reçoit une liste de profils.

---

# 2. Le Virtual DOM

Le code Scala :

```scala
<.div(
    <.h1("Bonjour")
)
```

ne crée pas directement du HTML.

Il construit un arbre d'objets Scala.

```
Scala

↓

Virtual DOM

↓

React

↓

DOM réel
```

React compare deux Virtual DOM afin de mettre à jour uniquement les éléments qui ont changé.

---

# 3. Les balises `<.`

`<.` est un objet contenant des méthodes qui représentent les balises HTML.

Exemples :

```scala
<.div(...)
```

```scala
<.p(...)
```

```scala
<.button(...)
```

```scala
<.table(...)
```

Chaque appel crée un élément du Virtual DOM.

---

# 4. Les attributs `^.`

`^.` permet de créer des attributs HTML ou des événements.

Exemples :

```scala
^.className := "container"
```

```scala
^.id := "login"
```

```scala
^.disabled := true
```

```scala
^.onClick --> Callback(...)
```

Les attributs sont ensuite attachés aux éléments HTML.

---

# 5. TagMod

TagMod représente une modification apportée à une balise.

Cela peut être :

- un attribut
- un événement
- un texte
- un composant
- un élément HTML

Par exemple :

```scala
<.button(
    ^.className := "btn",
    ^.onClick --> Callback.log("OK"),
    "Valider"
)
```

Tous les paramètres passés au bouton sont des TagMod.

---

# 6. Les Props

Les Props sont les données reçues par un composant depuis son parent.

Les Props sont **en lecture seule**.

Elles ne doivent jamais être modifiées.

Exemple :

```scala
case class Profile(
    name: String,
    age: Int
)
```

```scala
ProfileCardComponent(
    Profile("Singou",27)
)
```

Le composant reçoit le Profile mais ne peut pas le modifier.

---

# 7. Les case class

Les case class servent à représenter des modèles de données.

Exemple :

```scala
case class Profile(
    name: String,
    age: Int
)
```

Avantages :

- constructeur automatique
- equals
- hashCode
- toString
- copy

---

## copy

```scala
val p =
    Profile("Singou",27)
```

Créer un nouvel objet :

```scala
val updated =
    p.copy(
        age = 28
    )
```

L'ancien objet reste inchangé.

---

# 8. Le State

Le State représente les données qui appartiennent au composant et qui peuvent évoluer.

Exemple :

```scala
case class AccountState(
    balance: Int
)
```

```scala
.initialState(
    AccountState(1000)
)
```

Pour modifier le State :

```scala
$.modState { state =>

    state.copy(
        balance = state.balance + 100
    )

}
```

Le State est toujours remplacé par un nouvel objet.

---

# 9. Les différents render

## renderStatic

Aucune Props.

Aucun State.

Toujours le même rendu.

---

## render

Accès au Backend Scope uniquement.

---

## render_P

Accès aux Props.

---

## renderS

Accès au State.

```scala
.renderS(($, state) => ...)
```

---

## renderPS

Accès aux Props et au State.

```scala
.renderPS(($, props, state) => ...)
```

---

# 10. Callback

Un Callback représente une action à exécuter.

Exemple :

```scala
Callback.log("Bonjour")
```

Utilisation :

```scala
^.onClick --> Callback.log("Click")
```

---

# 11. Les collections

Une liste :

```scala
List(
    Profile(...),
    Profile(...)
)
```

Affichage :

```scala
profiles.toVdomArray { profile =>

    ProfileCardComponent(profile)

}
```

---

## zipWithIndex

Transforme :

```scala
List(A,B,C)
```

en

```scala
(A,0)

(B,1)

(C,2)
```

---

# 12. Pattern Matching

Déstructuration d'un Tuple.

```scala
case (name, age)
```

équivaut à :

```
Tuple

↓

name

↓

age
```

Exemple :

```scala
users.foreach {

    case (name, age) =>

        println(name)

}
```

---

# 13. Notes importantes

## Props

Les Props appartiennent au parent.

Le composant ne doit jamais les modifier.

---

## State

Le State appartient au composant.

Le composant peut le modifier.

---

## Philosophie React

Les Props répondent à la question :

> Que dois-je afficher ?

Le State répond à la question :

> Qu'est-ce qui peut changer ?

---

# 14. Les Callbacks

## Définition

Un `Callback` représente une action qui sera exécutée plus tard.

En Scala.js-React, les callbacks sont principalement utilisés pour répondre aux événements utilisateur (clic, saisie, soumission d'un formulaire, etc.) ou pour permettre à un composant enfant de notifier son parent.

Exemple simple :

```scala
Callback.log("Bonjour")
```

---

## Pourquoi les Callbacks existent-ils ?

En React, les données circulent du **parent vers l'enfant** grâce aux **Props**.

Cependant, lorsqu'un utilisateur interagit avec un composant enfant (clic sur un bouton, suppression d'un élément, etc.), c'est généralement le parent qui possède les données à modifier.

Le composant enfant ne modifie donc jamais directement le State du parent.

Il déclenche simplement un Callback fourni par celui-ci.

```
Parent
│
│  Props
▼
Enfant

Utilisateur clique

▼

Callback

▼

Parent met à jour son State
```

Cette architecture garantit un flux de données clair et prévisible.

---

## Exemple

### Parent

```scala
case class Props(
  onChangeName: Callback
)
```

### Enfant

```scala
<.button(
  ^.onClick --> props.onChangeName,
  "Changer le nom"
)
```

Le composant enfant ne connaît pas la logique métier.

Il se contente de signaler qu'un événement s'est produit.

---

## Callback vs Fonction

Il est important de distinguer une fonction Scala d'un `Callback`.

Une fonction :

```scala
() => Callback
```

est une fonction qui, lorsqu'elle est appelée, retourne un `Callback`.

Un Callback :

```scala
Callback
```

représente directement une action exécutable par Scala.js-React.

Dans la plupart des cas, lorsqu'un composant doit simplement déclencher une action, on préfère passer directement un `Callback` dans les Props plutôt qu'une fonction retournant un `Callback`.

Par exemple :

```scala
case class Props(
  onChangeName: Callback
)
```

est généralement préférable à :

```scala
case class Props(
  onChangeName: () => Callback
)
```

---

## Flux des données

React suit toujours le même principe :

```
Les données descendent.

Parent
    │
    ▼
 Props
    │
    ▼
 Enfant
```

Les événements remontent :

```
Enfant
    │
    ▼
 Callback
    │
    ▼
 Parent
```

On résume souvent cela par la phrase :

> **Data flows down, events flow up.**

---

## Bonnes pratiques

- Utiliser les Callbacks pour remonter les événements vers le parent.
- Garder le State dans le composant qui possède réellement les données.
- Préférer une `case class Props` pour transmettre plusieurs informations.
- Passer directement un `Callback` lorsque cela suffit.

---

## Erreurs fréquentes

❌ Modifier directement le State d'un parent depuis un composant enfant.

❌ Faire porter la logique métier au composant enfant.

Le rôle de l'enfant est uniquement de signaler un événement.

---

## Ce que nous avons découvert

- `Callback`
- `onClick -->`
- Communication Enfant → Parent
- Flux unidirectionnel des données
- `BackendScope`
- Différence entre fonction et `Callback`

---

## À retenir

- Les Props servent à transmettre des données.
- Les Callbacks servent à transmettre des événements.
- Le parent reste propriétaire du State.
- L'enfant ne fait qu'informer le parent qu'une action a eu lieu.

---

## Liens avec d'autres frameworks

| Scala.js-React | React (JS)            | Angular                      | Flutter                   |
| -------------- | --------------------- | ---------------------------- | ------------------------- |
| `Callback`     | Fonction (`() => {}`) | `@Output()` + `EventEmitter` | Callback (`VoidCallback`) |

Le principe est identique dans tous ces frameworks : le composant enfant ne modifie pas directement l'état du parent, il lui envoie un signal.

---

# 15. Les formulaires contrôlés (Controlled Components)

## Définition

Un formulaire contrôlé est un formulaire dont les valeurs sont entièrement pilotées par le **State** du composant.

Le DOM ne stocke jamais la valeur comme source de vérité.

C'est toujours le State qui décide de ce qui est affiché.

```
Utilisateur

      │
      ▼

Saisie dans un champ

      │
      ▼

onChange

      │
      ▼

State

      │
      ▼

React re-render

      │
      ▼

Input mis à jour
```

---

## Pourquoi les formulaires contrôlés existent-ils ?

Dans un formulaire HTML classique, la valeur est stockée directement dans le navigateur.

En React, le navigateur devient simplement un affichage.

La véritable donnée est conservée dans le State.

Cela permet :

- une validation plus simple ;
- une synchronisation des données ;
- un comportement prévisible ;
- un contrôle complet du formulaire.

---

## Exemple

```scala
case class FormState(
    name: String
)

.initialState(
    FormState(name = "")
)
```

Champ contrôlé :

```scala
<.input(
    ^.value := state.name,
    ^.onChange ==> { (e: ReactEventFromInput) =>
        $.modState(_.copy(
            name = e.target.value
        ))
    }
)
```

---

## Les événements

Contrairement à `onClick`, `onChange` reçoit un objet représentant l'événement.

```scala
ReactEventFromInput
```

La valeur saisie est accessible via :

```scala
e.target.value
```

L'événement contient également d'autres informations utiles :

- élément HTML concerné ;
- touches clavier ;
- modificateurs (`Ctrl`, `Shift`, etc.) ;
- contexte de l'action.

---

## Cycle de rendu React

Lorsqu'un utilisateur tape un caractère :

```
Utilisateur

↓

onChange

↓

ReactEventFromInput

↓

State

↓

Render

↓

Nouvel affichage
```

Cette boucle est appelée **React Rendering Cycle**.

---

## Bonnes pratiques

- Toujours utiliser un champ contrôlé (`value` + `onChange`).
- Utiliser une `case class` pour représenter le formulaire.
- Garder le State comme unique source de vérité.
- Utiliser `copy()` pour modifier le State.

---

## Erreurs fréquentes

❌ Lire directement la valeur du DOM.

❌ Modifier directement le State.

❌ Mélanger un champ contrôlé et non contrôlé.

---

## Ce que nous avons découvert

- `ReactEventFromInput`
- `^.value`
- `^.onChange`
- `<.input`
- `<.label`
- `^.tpe`
- React Rendering Cycle

---

## À retenir

Le DOM affiche les données.

Le State possède les données.

Le champ HTML n'est qu'une représentation du State.

---

## Liens avec d'autres frameworks

| Scala.js-React | React (JS)           | Angular                  | Flutter               |
| -------------- | -------------------- | ------------------------ | --------------------- |
| Champ contrôlé | Controlled Component | Reactive Forms / ngModel | TextEditingController |

---

# 16. Le Derived State

## Définition

Le **Derived State** (État dérivé) est une information calculée à partir du State existant.

Elle ne doit généralement pas être stockée dans le State.

---

## Exemple

État :

```scala
case class LoginState(
    email: String,
    password: String
)
```

Calcul :

```scala
val isValid =
    state.email.nonEmpty &&
    state.password.nonEmpty
```

`isValid` est dérivé des deux champs.

Il n'a pas besoin d'être stocké.

---

## Pourquoi éviter de stocker un Derived State ?

Si une donnée peut être calculée, la stocker crée un risque d'incohérence.

Exemple incorrect :

```scala
case class LoginState(
    email: String,
    password: String,
    isValid: Boolean
)
```

Il devient alors possible d'obtenir :

```
email = ""
password = ""
isValid = true
```

Le State est incohérent.

---

## Bonnes pratiques

Toujours préférer le calcul :

```scala
val isValid =
    state.email.nonEmpty &&
    state.password.nonEmpty
```

plutôt que :

```scala
state.isValid
```

lorsque cette valeur est entièrement déductible.

---

## Erreurs fréquentes

❌ Stocker des informations calculables.

❌ Dupliquer des données dans le State.

---

## Ce que nous avons découvert

- Derived State
- Validation de formulaire
- `^.disabled`
- `^.classSet`
- Calcul local (`val isValid`)

---

## À retenir

Le State doit contenir uniquement les informations nécessaires.

Tout ce qui peut être calculé doit être calculé.

---

## Liens avec d'autres frameworks

Le principe du Derived State est présent dans tous les frameworks modernes :

- React
- Angular (Signals / Computed)
- Flutter (getters calculés)
- Jetpack Compose

---

# Glossaire

## Builder

Objet permettant de construire progressivement un composant `ScalaComponent`.

---

## Props

Données reçues par un composant depuis son parent.

---

## State

Données internes appartenant au composant.

---

## Callback

Action exécutée en réponse à un événement.

---

## BackendScope

Objet représentant le contexte d'un composant. Il permet notamment d'accéder aux Props, au State et aux méthodes de mise à jour (`modState`, `setState`, etc.).

---

## Virtual DOM

Représentation en mémoire de l'interface utilisateur utilisée par React pour calculer les mises à jour du DOM réel.

---

## TagMod

Élément pouvant modifier une balise HTML (attribut, événement, texte, composant, etc.).

---

## Controlled Component

Champ de formulaire dont la valeur est entièrement contrôlée par le State.

---

## Derived State

Information calculée à partir du State, qui ne doit généralement pas être stockée.
