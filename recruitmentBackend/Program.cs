
using recruitmentBackend.Api;
using recruitmentBackend.Persistence;
using recruitmentBackend.Service;
using recruitmentBackend.Telemetry;
using Microsoft.EntityFrameworkCore;
using Oracle.EntityFrameworkCore;

var builder = WebApplication.CreateBuilder(args);

builder.Services.AddValidation();
builder.Services.AddControllersWithViews();
builder.Services.AddOpenApi();
builder.Services.AddHealthChecks()
    .AddDbContextCheck<ApplicationDbContext>();

// OpenAPI enablement
builder.Services.AddOpenApi();


var dbEngineEnvironment = builder.Configuration["DB_TYPE"];

string dbEngine;
string dbUserName;
string dbPassword;
string dbName;
string dbHost;
string dbPort;
string dbArgs;

if (string.IsNullOrWhiteSpace(dbEngineEnvironment))
{
    // Generation-time configuration
    dbEngine = "${dbEngine}";
    dbUserName = "postgres";
    dbPassword = "${dbPassword}";
    dbName = "recruitment";
    dbHost = "localhost";
    dbPort = "5432";
    dbArgs = "${dbArgs}";
}
else
{
    // Runtime environment configuration
    dbEngine = dbEngineEnvironment;
    dbUserName = builder.Configuration["DB_USER_NAME"]
        ?? throw new InvalidOperationException("DB_USER_NAME is required when DB_ENGINE is provided.");

    dbPassword = builder.Configuration["DB_PASSWORD"]
        ?? throw new InvalidOperationException("DB_PASSWORD is required when DB_ENGINE is provided.");

    dbName = builder.Configuration["DB_NAME"]
        ?? throw new InvalidOperationException("DB_NAME is required when DB_ENGINE is provided.");

    dbHost = builder.Configuration["DB_HOST"]
        ?? throw new InvalidOperationException("DB_HOST is required when DB_ENGINE is provided.");

    dbPort = builder.Configuration["DB_PORT"]
        ?? throw new InvalidOperationException("DB_PORT is required when DB_ENGINE is provided.");

    dbArgs = builder.Configuration["DB_ARGS"] ?? "";

    }

builder.Services.AddDbContext<ApplicationDbContext>(options =>
{
    var connectionString =
        $"Host={dbHost};Port={dbPort};Database={dbName};Username={dbUserName};Password={dbPassword}";

    if (!string.IsNullOrWhiteSpace(dbArgs))
    {
//        connectionString += dbArgs.Trim().Trim(';') + ";";
    }

    if (dbEngine.Equals("mysql", StringComparison.OrdinalIgnoreCase))
    {
        options.UseMySQL(connectionString);
    }
    else if (dbEngine.Equals("mariadb", StringComparison.OrdinalIgnoreCase))
    {
        options.UseMySQL(connectionString);
    }
    else if (dbEngine.Equals("sqlite", StringComparison.OrdinalIgnoreCase))
    {
        options.UseSqlite(connectionString);
    }
    else if (dbEngine.Equals("sqlserver", StringComparison.OrdinalIgnoreCase) ||
             dbEngine.Equals("azuresql", StringComparison.OrdinalIgnoreCase))
    {
        options.UseSqlServer(connectionString);
    }
    else if (dbEngine.Equals("oracle", StringComparison.OrdinalIgnoreCase))
    {
        options.UseOracle(connectionString);
    }
    else if (dbEngine.Equals("mongodb", StringComparison.OrdinalIgnoreCase))
    {
        options.UseMongoDB(connectionString);
    }
    else if (dbEngine.Equals("inmemory", StringComparison.OrdinalIgnoreCase))
    {
        options.UseInMemoryDatabase("recruitmentBackend");
    }
    else if (dbEngine.Equals("cosmosdb", StringComparison.OrdinalIgnoreCase))
    {
        var cosmosEndpoint = builder.Configuration["DB_ENDPOINT"]
            ?? throw new InvalidOperationException(
                "DB_ENDPOINT is required for Cosmos DB.");

        var cosmosKey = builder.Configuration["DB_KEY"]
            ?? throw new InvalidOperationException(
                "DB_KEY is required for Cosmos DB.");

        options.UseCosmos(
            cosmosEndpoint,
            cosmosKey,
            dbName);
    }
    else if (dbEngine.Equals("postgres", StringComparison.OrdinalIgnoreCase))
    {
        options.UseNpgsql(connectionString);
    }
    else
    {
        throw new InvalidOperationException(
            "Unsupported or missing database engine configuration.");
    }
    // etc.
});

    builder.Services.AddScoped<IOrganizationRepository, OrganizationRepository>();
    builder.Services.AddScoped<IDepartmentRepository, DepartmentRepository>();
    builder.Services.AddScoped<IRecruiterRepository, RecruiterRepository>();
    builder.Services.AddScoped<IHiringManagerRepository, HiringManagerRepository>();
    builder.Services.AddScoped<IEmployeeRepository, EmployeeRepository>();
    builder.Services.AddScoped<IAgencyRepository, AgencyRepository>();
    builder.Services.AddScoped<IAgencyRecruiterRepository, AgencyRecruiterRepository>();
    builder.Services.AddScoped<IVendorAgreementRepository, VendorAgreementRepository>();
    builder.Services.AddScoped<ISourcingChannelRepository, SourcingChannelRepository>();
    builder.Services.AddScoped<IJobRequisitionRepository, JobRequisitionRepository>();
    builder.Services.AddScoped<IJobPostingRepository, JobPostingRepository>();
    builder.Services.AddScoped<ICandidateRepository, CandidateRepository>();
    builder.Services.AddScoped<IResumeRepository, ResumeRepository>();
    builder.Services.AddScoped<IWorkExperienceRepository, WorkExperienceRepository>();
    builder.Services.AddScoped<IEducationRepository, EducationRepository>();
    builder.Services.AddScoped<ICertificationRepository, CertificationRepository>();
    builder.Services.AddScoped<ISkillRepository, SkillRepository>();
    builder.Services.AddScoped<IApplicationRepository, ApplicationRepository>();
    builder.Services.AddScoped<IApplicationStageHistoryRepository, ApplicationStageHistoryRepository>();
    builder.Services.AddScoped<IInterviewRepository, InterviewRepository>();
    builder.Services.AddScoped<IInterviewFeedbackRepository, InterviewFeedbackRepository>();
    builder.Services.AddScoped<IAssessmentRepository, AssessmentRepository>();
    builder.Services.AddScoped<IOfferRepository, OfferRepository>();
    builder.Services.AddScoped<IOfferApprovalRepository, OfferApprovalRepository>();
    builder.Services.AddScoped<IBackgroundCheckRepository, BackgroundCheckRepository>();
    builder.Services.AddScoped<IReferralRepository, ReferralRepository>();
    builder.Services.AddScoped<ICommunicationRepository, CommunicationRepository>();
    builder.Services.AddScoped<IEmploymentRepository, EmploymentRepository>();
    builder.Services.AddScoped<IOnboardingTaskRepository, OnboardingTaskRepository>();

    builder.Services.AddScoped<IOrganizationService, OrganizationService>();
    builder.Services.AddScoped<IDepartmentService, DepartmentService>();
    builder.Services.AddScoped<IRecruiterService, RecruiterService>();
    builder.Services.AddScoped<IHiringManagerService, HiringManagerService>();
    builder.Services.AddScoped<IEmployeeService, EmployeeService>();
    builder.Services.AddScoped<IAgencyService, AgencyService>();
    builder.Services.AddScoped<IAgencyRecruiterService, AgencyRecruiterService>();
    builder.Services.AddScoped<IVendorAgreementService, VendorAgreementService>();
    builder.Services.AddScoped<ISourcingChannelService, SourcingChannelService>();
    builder.Services.AddScoped<IJobRequisitionService, JobRequisitionService>();
    builder.Services.AddScoped<IJobPostingService, JobPostingService>();
    builder.Services.AddScoped<ICandidateService, CandidateService>();
    builder.Services.AddScoped<IResumeService, ResumeService>();
    builder.Services.AddScoped<IWorkExperienceService, WorkExperienceService>();
    builder.Services.AddScoped<IEducationService, EducationService>();
    builder.Services.AddScoped<ICertificationService, CertificationService>();
    builder.Services.AddScoped<ISkillService, SkillService>();
    builder.Services.AddScoped<IApplicationService, ApplicationService>();
    builder.Services.AddScoped<IApplicationStageHistoryService, ApplicationStageHistoryService>();
    builder.Services.AddScoped<IInterviewService, InterviewService>();
    builder.Services.AddScoped<IInterviewFeedbackService, InterviewFeedbackService>();
    builder.Services.AddScoped<IAssessmentService, AssessmentService>();
    builder.Services.AddScoped<IOfferService, OfferService>();
    builder.Services.AddScoped<IOfferApprovalService, OfferApprovalService>();
    builder.Services.AddScoped<IBackgroundCheckService, BackgroundCheckService>();
    builder.Services.AddScoped<IReferralService, ReferralService>();
    builder.Services.AddScoped<ICommunicationService, CommunicationService>();
    builder.Services.AddScoped<IEmploymentService, EmploymentService>();
    builder.Services.AddScoped<IOnboardingTaskService, OnboardingTaskService>();

// apply the service resolver
builder.Services.AddScoped<IServiceResolver, ServiceResolver>();

builder.Services.AddSingleton<ApplicationTelemetry>();


var app = builder.Build();


// OpenAPI handling
app.MapOpenApi();

app.UseSwaggerUI(options =>
{
    options.SwaggerEndpoint(
        "/openapi/v1.json",
        "Application API v1"
    );
});

// Health endpoint
app.MapHealthChecks("/health");

using (var scope = app.Services.CreateScope())
{
    var db = scope.ServiceProvider.GetRequiredService<ApplicationDbContext>();
    // Testing uses a shared SQLite file; wipe it so unique indexes (e.g. email) don't fail on re-runs.
    if (app.Environment.IsEnvironment("Testing"))
    {
        db.Database.EnsureDeleted();
    }

    // EnsureCreated does not alter an existing schema. If you changed relationships locally,
    // recreate the MySQL database (docker compose down -v && docker compose up -d).
    db.Database.EnsureCreated();
}

if (app.Environment.IsDevelopment())
{
    app.MapOpenApi();
}

app.MapControllerRoute(
    name: "default",
    pattern: "{controller=Home}/{action=Index}/{id?}");


    app.MapOrganizationEndpoints();
    app.MapDepartmentEndpoints();
    app.MapRecruiterEndpoints();
    app.MapHiringManagerEndpoints();
    app.MapEmployeeEndpoints();
    app.MapAgencyEndpoints();
    app.MapAgencyRecruiterEndpoints();
    app.MapVendorAgreementEndpoints();
    app.MapSourcingChannelEndpoints();
    app.MapJobRequisitionEndpoints();
    app.MapJobPostingEndpoints();
    app.MapCandidateEndpoints();
    app.MapResumeEndpoints();
    app.MapWorkExperienceEndpoints();
    app.MapEducationEndpoints();
    app.MapCertificationEndpoints();
    app.MapSkillEndpoints();
    app.MapApplicationEndpoints();
    app.MapApplicationStageHistoryEndpoints();
    app.MapInterviewEndpoints();
    app.MapInterviewFeedbackEndpoints();
    app.MapAssessmentEndpoints();
    app.MapOfferEndpoints();
    app.MapOfferApprovalEndpoints();
    app.MapBackgroundCheckEndpoints();
    app.MapReferralEndpoints();
    app.MapCommunicationEndpoints();
    app.MapEmploymentEndpoints();
    app.MapOnboardingTaskEndpoints();

app.Run();

public partial class Program { }

