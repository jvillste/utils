(ns displayplacer
  (:require [babashka.process :as process]
            [clojure.string :as string]))


(defn set-angle [angle]
  (let [display-id (-> (:out (process/shell {:out :string}
                                            "/opt/homebrew/bin/displayplacer" "list"))
                       (string/split #"\n")
                       (first)
                       (subs 22))]
    (process/shell "/opt/homebrew/bin/displayplacer"
                   (str "id:" display-id " degree:" angle))))

(defn set-display-to-portrait []
  (set-angle 90))

(defn set-display-to-landscape []
  (set-angle 0))
