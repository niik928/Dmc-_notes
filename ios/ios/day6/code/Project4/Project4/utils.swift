//
//  utils.swift
//  Project4
//
//  Created by Amit Kulkarni on 06/01/25.
//


struct Config {
    let baseUrl = "http://localhost:4000"
}

let config = Config()
func createUrl(path: String) -> String {
    return "\(config.baseUrl)/\(path)"
}
