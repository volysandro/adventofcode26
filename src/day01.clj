(ns day01
  (:require [clojure.string :as str]))

(defn parse [s]
  (map parse-long (str/split-lines (str/trim s))))

(defn part1 [ids]
  (->> (frequencies ids)
       (sort-by val >)
       (take 3)
       (map key)
       (reduce *)))

(def input (parse (slurp "inputs/01.txt")))

(defn -main [] (println (part1 input)))

(comment
  (def sample "57\n57\n55\n57\n76\n78\n57\n45\n43\n78\n43\n76\n43\n78\n57\n45\n57\n76\n43\n43\n76")
  (frequencies (parse sample))
  (part1 (parse sample))
  (part1 input))

(defn top3-product [cmp ids]
  (->> (frequencies ids)
       (sort-by val cmp)
       (take 3)
       (map key)
       (reduce *)))

(def part1 (partial top3-product >))
(def part2 (partial top3-product <))

(defn -main [] (println (part1 input) (part2 input)))

(comment
  (part2 (parse sample))
  (part2 input))
