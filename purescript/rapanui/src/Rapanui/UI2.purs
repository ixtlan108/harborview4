module Rapanui.UI2 where

import Prelude
import Data.Maybe (Maybe(..))
import Data.Array ((:))
import DOM.HTML.Indexed.InputType (InputType(..))
import Halogen.HTML as HH
import Halogen.HTML.Events as HE
import Halogen.HTML.Properties as HP
import Halogen.HTML (HTML, ClassName(..), AttrName(..))
import Rapanui.Common (MainAction(..))

ednum :: forall w. Maybe String -> HTML w MainAction
ednum val = 
  HH.span [ HP.classes [ ClassName "form-group" ]]
    [ HH.label [ HP.classes [ ClassName "ps-label ps-mr-1" ]]
      [ HH.text "Edition#",
        case val of
          Nothing ->
            HH.input [HP.type_ InputText, HP.classes [ ClassName "form-control ps-input" ]]
          Just val1 ->
            HH.input [HP.type_ InputText, HP.classes [ ClassName "form-control ps-input" ], HP.value val1]
      ]
    ]

edtype:: forall w. String -> HTML w MainAction
edtype selected =
  HH.span [ HP.classes [ ClassName "form-group" ]]
    [ HH.label [ HP.classes [ ClassName "ps-label ps-mr-1" ]]
      [ HH.text "Risc",
        let
          opts = 
            [
              HH.option
                [ HP.value "-"
                , HP.selected ("-" == selected)]
                [ HH.text "-"]
              , HH.option
                [ HP.value "1"
                , HP.selected ("1" == selected)]
                [ HH.text "T.P."]
              , HH.option
                [ HP.value "2"
                , HP.selected ("2" == selected)]
                [ HH.text "BAT"]
              , HH.option
                [ HP.value "3"
                , HP.selected ("3" == selected)]
                [ HH.text "M.E."]
              , HH.option
                [ HP.value "4"
                , HP.selected ("4" == selected)]
                [ HH.text "E.A."]
              , HH.option
                [ HP.value "5"
                , HP.selected ("5" == selected)]
                [ HH.text "H.C."]
              , HH.option
                [ HP.value "6"
                , HP.selected ("6" == selected)]
                [ HH.text "S.P"]
              , HH.option
                [ HP.value "7"
                , HP.selected ("7" == selected)]
                [ HH.text "HCol"]
            ]
        in
        HH.select
          [ HP.classes [ ClassName "form-control ps-select" ]
          , HE.onValueChange IntervalChange
          , HP.disabled false ]
          opts
          ]
        ]

xprints:: forall w. Boolean -> HTML w MainAction
xprints checked =
  let
    btnId = "switchx"
  in
  HH.div
    [ HP.classes [ ClassName "form-check form-switch img-scroll--header ps-mt-auto ps-mr-1" ]]
    [ HH.input
      [ HP.type_ InputCheckbox
      , HP.classes [ ClassName "form-check-input" ]
      , HP.id btnId
      , HP.disabled false
      , HE.onChecked (IsActive 2)
      , HP.checked checked
      ]
    , HH.label
      [ HP.attr (AttrName "for") btnId
      , HP.classes [ ClassName "form-check-label ps-label"]
      ]
      [ HH.text "Search all prints" ]
    ]

view :: forall w. HTML w MainAction
view = 
  HH.div
    [ HP.classes [ ClassName "section" ]]
    [
      HH.button [HE.onClick FetchPurchases, HP.classes [ ClassName "btn ps-btn btn-outline-success"]] [HH.text "Button 2"]
    , HH.div
      [ HP.classes [ ClassName "div-outer" ]]
      [
      HH.div
        [ HP.classes [ ClassName "div-inner" ]]
        [
          HH.button [HE.onClick FetchPurchases, HP.classes [ ClassName "btn ps-btn btn-outline-danger"]] [HH.text "Button 1"]
        ]
      , HH.div
        [ HP.classes [ ClassName "div-inner-2" ]]
        [
          HH.button [HE.onClick FetchPurchases, HP.classes [ ClassName "btn ps-btn btn-outline-dark"]] [HH.text "Button 4"]
          , HH.button [HE.onClick FetchPurchases, HP.classes [ ClassName "btn ps-btn btn-outline-info"]] [HH.text "Button 5"]
          , HH.button [HE.onClick FetchPurchases, HP.classes [ ClassName "btn ps-btn btn-outline-light"]] [HH.text "Button 6"]
        ]
      ]
    , HH.div
      [ HP.classes [ ClassName "div-outer-2" ]]
      [
        HH.button [HE.onClick FetchPurchases, HP.classes [ ClassName "btn ps-btn btn-outline-success"]] [HH.text "Button 3"]
        , ednum Nothing
        , edtype "-"
        , xprints true
      ]
    ]
