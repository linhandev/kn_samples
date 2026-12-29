package example

import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.Scope

@Scope annotation class AppScope

interface Cache<T>

@ContributesBinding(AppScope::class)
class LruCache<T> : Cache<T>
