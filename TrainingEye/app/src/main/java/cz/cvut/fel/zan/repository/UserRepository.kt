package cz.cvut.fel.zan.repository

import cz.cvut.fel.zan.dao.UserDAO
import cz.cvut.fel.zan.entity.User

class UserRepository(private val userDao: UserDAO) {

    fun getUser(username: String): User? = userDao.getUser(username)

    fun saveUser(user: User) = userDao.insertUser(user)

}