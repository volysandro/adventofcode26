(ns day02
  (:require [clojure.string :as str]))

(def color-idx (zipmap "roygbv" (range)))

(defn step-dist [cur t]
  (inc (mod (- t cur 1) 6)))

(defn travel [program]
  (->> (keep color-idx program)
       (reduce (fn [[pos total] t]
                 [t (+ total (step-dist pos t))])
               [0 0])
       second))

(def input (str/trim (slurp "inputs/02.txt")))

(defn -main [] (println (travel input)))

(comment
  (map travel ["obbvb" "roygbv" "vbgyor" "vvvvvv"])
  (travel input))

(defn travel-greedy [program]
  (loop [counts (frequencies (keep color-idx program))
         cur 0
         total 0]
    (if-let [t (->> (range 6)
                    (map #(mod (- cur %) 6))
                    (some #(when (pos? (get counts % 0)) %)))]
      (recur (update counts t dec) t (+ total (step-dist cur t)))
      total)))

(defn -main [] (println (travel input) (travel-greedy input)))

(comment
  (map travel-greedy ["rybryb" "vrvbvg" "groovyyoyo" "roygbvroygbvroygbv"])
  (travel-greedy input))
