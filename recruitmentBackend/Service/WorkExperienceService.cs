
using recruitmentBackend.Domain;
using recruitmentBackend.Persistence;
using recruitmentBackend.Contracts;
using recruitmentBackend.Telemetry;

namespace recruitmentBackend.Service;

public interface IWorkExperienceService
{

    Task Create(WorkExperience model, CancellationToken cancellationToken);
    Task<bool> Update(WorkExperience model, CancellationToken cancellationToken);
    Task<WorkExperience?> Get(IdentifierRequest identifier, CancellationToken cancellationToken);
    Task<IReadOnlyList<WorkExperience>> GetAll(CancellationToken cancellationToken);
    Task<bool> Delete(IdentifierRequest identifier, CancellationToken cancellationToken);
    // ------------------------------
    // Single Associations
    // -------------------------------
    Task<bool> AssignResume(AssociationRequest request, CancellationToken cancellationToken);
    Task<bool> UnassignResume(AssociationRequest request, CancellationToken cancellationToken);


}

public class WorkExperienceService : IWorkExperienceService
{
    private readonly ApplicationTelemetry _telemetry;
    private readonly IWorkExperienceRepository _repository;
    private readonly ILogger<WorkExperienceService> _logger;
    private readonly IServiceResolver _serviceResolver;


    public WorkExperienceService(
        ApplicationTelemetry telemetry,
        IWorkExperienceRepository repository,
        ILogger<WorkExperienceService> logger,
        IServiceResolver serviceResolver)
    {
        _telemetry = telemetry;
        _repository = repository;
        _logger = logger;
        _serviceResolver = serviceResolver;
    }

    public async Task Create(WorkExperience model, CancellationToken cancellationToken)
    {
        try
        {
            await _telemetry.Execute(
                "WorkExperience",
                "CreateWorkExperience",
                () => _repository.AddAsync(model, cancellationToken));
        }
        catch (Exception ex)
        {
            _logger.LogError(
                    ex,
                    "Unexpected error while creating Transaction.");
        }
    }

    public async Task<bool> Update(WorkExperience model, CancellationToken cancellationToken)
    {
        try
        {
            var existing = await _repository.GetByIdAsync(model.Id, cancellationToken);
            if (existing is null)
            {
                return false;
            }
            existing.CompanyName = model.CompanyName;
            existing.JobTitle = model.JobTitle;
            existing.StartDate = model.StartDate;
            existing.EndDate = model.EndDate;
            existing.Description = model.Description;
            existing.EmploymentType = model.EmploymentType;

            await _telemetry.Execute(
                "WorkExperience",
                "UpdateWorkExperience",
                () => _repository.UpdateAsync(existing, cancellationToken));
        }
        catch (Exception ex)
        {
            _logger.LogError(
                    ex,
                    "Unexpected error while creating Transaction.");
            return false;
        }
        return true;
    }

    public Task<WorkExperience?> Get(IdentifierRequest identifier, CancellationToken cancellationToken)
    => _repository.GetByIdAsync(identifier.Id, cancellationToken);

    public Task<IReadOnlyList<WorkExperience>> GetAll(CancellationToken cancellationToken)
    => _repository.GetAllAsync(cancellationToken);

    public async Task<bool> Delete(IdentifierRequest identifier, CancellationToken cancellationToken)
    {
        var existing = await _repository.GetByIdAsync(identifier.Id, cancellationToken);
        if (existing is null)
        {
            return false;
        }

        try
        {
            await _telemetry.Execute(
                "WorkExperience",
                "UpdateWorkExperience",
                () => _repository.DeleteAsync(existing, cancellationToken));
        }
        catch (Exception ex)
        {
            _logger.LogError(
                    ex,
                    "Unexpected error while creating Transaction.");
            return false;
        }
        return true;
    }

    public async Task<bool> AssignResume(AssociationRequest request, CancellationToken cancellationToken)
    {

        var parent = await _repository.GetByIdAsync(request.ParentId, cancellationToken);
        if (parent is null)
        {
            _logger.LogError("No WorkExperience found using Id {ParentId}", request.ParentId);
            return false;
        }

        try
        {
            var childRequest = new IdentifierRequest
            {
                Id = request.ChildId,
            };

            var child = await _serviceResolver.Get<ResumeService>().Get(childRequest, cancellationToken);
            parent.Resume = child;
            await Update(parent, cancellationToken);
        }
        catch (Exception ex)
        {
            _logger.LogError(
                    ex,
                    "Unexpected error while creating Transaction.");
            return false;
        }
        return true;
    }

    public async Task<bool> UnassignResume(AssociationRequest request, CancellationToken cancellationToken)
    {
        var parent = await _repository.GetByIdAsync(request.ParentId, cancellationToken);
        if (parent is null)
        {
            _logger.LogError("No WorkExperience found using Id {ParentId}", request.ParentId);
            return false;
        }

        try
        {
            parent.Resume = null;
            await Update(parent, cancellationToken);
        }
        catch (Exception ex)
        {
            _logger.LogError(
                    ex,
                    "Unexpected error while creating Transaction.");
            return false;
        }
        return true;
    }




}
