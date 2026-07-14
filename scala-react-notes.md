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

# À compléter

- Callback avancé
- Hooks
- Router
- Reusability
- API REST
- Context
- Optimisations
- Testing
