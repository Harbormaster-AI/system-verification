
using recruitmentBackend.Domain;
using recruitmentBackend.Persistence;
using recruitmentBackend.Contracts;
using recruitmentBackend.Telemetry;

namespace recruitmentBackend.Service;

public interface IAgencyService
{

    Task Create(Agency model, CancellationToken cancellationToken);
    Task<bool> Update(Agency model, CancellationToken cancellationToken);
    Task<Agency?> Get(IdentifierRequest identifier, CancellationToken cancellationToken);
    Task<IReadOnlyList<Agency>> GetAll(CancellationToken cancellationToken);
    Task<bool> Delete(IdentifierRequest identifier, CancellationToken cancellationToken);
    // ------------------------------
    // Single Associations
    // -------------------------------

    Task<bool> AddToRecruiters(MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task<bool> RemoveFromRecruiters(MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task<bool> AddToVendorAgreements(MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task<bool> RemoveFromVendorAgreements(MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task<bool> AddToBackgroundChecks(MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task<bool> RemoveFromBackgroundChecks(MultipleAssociationRequest request, CancellationToken cancellationToken);

}

public class AgencyService : IAgencyService
{
    private readonly ApplicationTelemetry _telemetry;
    private readonly IAgencyRepository _repository;
    private readonly ILogger<AgencyService> _logger;
    private readonly IServiceResolver _serviceResolver;


    public AgencyService(
        ApplicationTelemetry telemetry,
        IAgencyRepository repository,
        ILogger<AgencyService> logger,
        IServiceResolver serviceResolver)
    {
        _telemetry = telemetry;
        _repository = repository;
        _logger = logger;
        _serviceResolver = serviceResolver;
    }

    public async Task Create(Agency model, CancellationToken cancellationToken)
    {
        try
        {
            await _telemetry.Execute(
                "Agency",
                "CreateAgency",
                () => _repository.AddAsync(model, cancellationToken));
        }
        catch (Exception ex)
        {
            _logger.LogError(
                    ex,
                    "Unexpected error while creating Transaction.");
        }
    }

    public async Task<bool> Update(Agency model, CancellationToken cancellationToken)
    {
        try
        {
            var existing = await _repository.GetByIdAsync(model.Id, cancellationToken);
            if (existing is null)
            {
                return false;
            }
            existing.Name = model.Name;
            existing.Website = model.Website;
            existing.AgencyType = model.AgencyType;

            await _telemetry.Execute(
                "Agency",
                "UpdateAgency",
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

    public Task<Agency?> Get(IdentifierRequest identifier, CancellationToken cancellationToken)
    => _repository.GetByIdAsync(identifier.Id, cancellationToken);

    public Task<IReadOnlyList<Agency>> GetAll(CancellationToken cancellationToken)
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
                "Agency",
                "UpdateAgency",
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


    public async Task<bool> AddToRecruiters(MultipleAssociationRequest request, CancellationToken cancellationToken)
    {
        try
        {
            await _telemetry.Execute(
                "Agency",
                "AddToRecruiters",
                () => _repository.AddToRecruitersAsync(request, cancellationToken));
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

    public async Task<bool> RemoveFromRecruiters(MultipleAssociationRequest request, CancellationToken cancellationToken)
    {
        try
        {
            await _telemetry.Execute(
                "Agency",
                "RemoveFromRecruiters",
                () => _repository.RemoveFromRecruitersAsync(request, cancellationToken));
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

    public async Task<bool> AddToVendorAgreements(MultipleAssociationRequest request, CancellationToken cancellationToken)
    {
        try
        {
            await _telemetry.Execute(
                "Agency",
                "AddToVendorAgreements",
                () => _repository.AddToVendorAgreementsAsync(request, cancellationToken));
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

    public async Task<bool> RemoveFromVendorAgreements(MultipleAssociationRequest request, CancellationToken cancellationToken)
    {
        try
        {
            await _telemetry.Execute(
                "Agency",
                "RemoveFromVendorAgreements",
                () => _repository.RemoveFromVendorAgreementsAsync(request, cancellationToken));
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

    public async Task<bool> AddToBackgroundChecks(MultipleAssociationRequest request, CancellationToken cancellationToken)
    {
        try
        {
            await _telemetry.Execute(
                "Agency",
                "AddToBackgroundChecks",
                () => _repository.AddToBackgroundChecksAsync(request, cancellationToken));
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

    public async Task<bool> RemoveFromBackgroundChecks(MultipleAssociationRequest request, CancellationToken cancellationToken)
    {
        try
        {
            await _telemetry.Execute(
                "Agency",
                "RemoveFromBackgroundChecks",
                () => _repository.RemoveFromBackgroundChecksAsync(request, cancellationToken));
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
