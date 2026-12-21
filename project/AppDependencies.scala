import sbt._

object AppDependencies {

  private val bootstrapVersion = "10.10.0"
  private val hmrcMongoVersion = "2.15.0"

  val compile = Seq(
    play.sbt.PlayImport.ws,
    "uk.gov.hmrc"         %% "play-frontend-hmrc-play-30"             % "13.19.0",
    "uk.gov.hmrc"         %% "play-conditional-form-mapping-play-30"  % "3.5.0",
    "uk.gov.hmrc"         %% "bootstrap-frontend-play-30"             % bootstrapVersion,
    "uk.gov.hmrc.mongo"   %% "hmrc-mongo-play-30"                     % hmrcMongoVersion,
    "uk.gov.hmrc"         %% "domain-play-30"                         % "10.0.0",
    "org.typelevel"       %% "cats-core"                              % "2.13.0",
    "com.univocity"       %  "univocity-parsers"                      % "2.9.1",
  )

  val test = Seq(
    "uk.gov.hmrc"           %% "bootstrap-test-play-30"   % bootstrapVersion,
    "uk.gov.hmrc.mongo"     %% "hmrc-mongo-test-play-30"  % hmrcMongoVersion,
    "org.scalatest"         %% "scalatest"                % "3.2.19",
    "org.scalatestplus"     %% "scalacheck-1-17"          % "3.2.18.0",
    "org.scalacheck"        %% "scalacheck"               % "1.18.1",
    "org.jsoup"             % "jsoup"                     % "1.21.1",
    "com.vladsch.flexmark"  % "flexmark-all"              % "0.64.8"
  ).map(_ % "test, it")

  def apply(): Seq[ModuleID] = compile ++ test
}
